package com.publicopinion.analysis.service;

import com.publicopinion.analysis.repository.OpinionDataRepository;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class VisualizationService {
    private final OpinionDataRepository opinionDataRepository;
    private final SentimentService sentimentService;

    public VisualizationService(OpinionDataRepository opinionDataRepository, SentimentService sentimentService) {
        this.opinionDataRepository = opinionDataRepository;
        this.sentimentService = sentimentService;
    }

    public Map<String, Object> dashboard() {
        Map<String, Object> data = new HashMap<>();
        data.put("totalOpinion", opinionDataRepository.count());
        data.put("sentimentRatio", sentimentService.sentimentRatio());
        data.put("trend", sentimentService.trend());
        return data;
    }
}
