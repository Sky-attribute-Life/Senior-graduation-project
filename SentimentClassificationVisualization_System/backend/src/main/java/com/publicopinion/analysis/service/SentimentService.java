package com.publicopinion.analysis.service;

import com.publicopinion.analysis.entity.OpinionData;
import com.publicopinion.analysis.entity.SentimentResult;
import com.publicopinion.analysis.repository.OpinionDataRepository;
import com.publicopinion.analysis.repository.SentimentResultRepository;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class SentimentService extends CrudService<SentimentResult> {
    private static final List<String> POSITIVE = List.of("好", "优秀", "满意", "支持", "喜欢", "提升", "安全", "positive", "good");
    private static final List<String> NEGATIVE = List.of("差", "投诉", "风险", "失望", "反对", "故障", "危机", "negative", "bad");
    private final OpinionDataRepository opinionDataRepository;
    private final SentimentResultRepository resultRepository;

    public SentimentService(SentimentResultRepository resultRepository, OpinionDataRepository opinionDataRepository) {
        super(resultRepository);
        this.resultRepository = resultRepository;
        this.opinionDataRepository = opinionDataRepository;
    }

    public SentimentResult analyze(Long opinionDataId) {
        OpinionData data = opinionDataRepository.findById(opinionDataId)
                .orElseThrow(() -> new IllegalArgumentException("Opinion data not found"));
        SentimentResult result = classify(data.getContent());
        result.setOpinionDataId(data.getId());
        return resultRepository.save(result);
    }

    public SentimentResult classify(String content) {
        String text = content == null ? "" : content.toLowerCase(Locale.ROOT);
        long positive = POSITIVE.stream().filter(text::contains).count();
        long negative = NEGATIVE.stream().filter(text::contains).count();
        SentimentResult result = new SentimentResult();
        result.setContent(content);
        result.setSentiment(positive == negative ? "NEUTRAL" : positive > negative ? "POSITIVE" : "NEGATIVE");
        result.setScore((positive - negative) / 10.0);
        result.setKeywords(extractKeywords(text));
        return result;
    }

    public Map<String, Long> sentimentRatio() {
        return resultRepository.countBySentimentGroup().stream()
                .collect(Collectors.toMap(row -> String.valueOf(row[0]), row -> (Long) row[1]));
    }

    public List<Map<String, Object>> trend() {
        return resultRepository.trendByDay().stream()
                .map(row -> Map.<String, Object>of("date", row[0], "count", row[1]))
                .toList();
    }

    private String extractKeywords(String text) {
        return Arrays.stream(text.replaceAll("[^\\p{IsHan}a-zA-Z0-9\\s]", " ").split("\\s+"))
                .filter(word -> word.length() >= 2)
                .limit(6)
                .collect(Collectors.joining(","));
    }
}
