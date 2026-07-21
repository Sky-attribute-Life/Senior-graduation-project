package com.publicopinion.analysis.controller;

import com.publicopinion.analysis.dto.ApiResponse;
import com.publicopinion.analysis.entity.SentimentResult;
import com.publicopinion.analysis.service.SentimentService;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sentiments")
public class SentimentController extends CrudController<SentimentResult> {
    private final SentimentService sentimentService;

    public SentimentController(SentimentService service) {
        super(service);
        this.sentimentService = service;
    }

    @PostMapping("/analyze/{opinionDataId}")
    public ApiResponse<SentimentResult> analyze(@PathVariable Long opinionDataId) {
        return ApiResponse.ok(sentimentService.analyze(opinionDataId));
    }

    @PostMapping("/classify")
    public ApiResponse<SentimentResult> classify(@RequestBody Map<String, String> body) {
        return ApiResponse.ok(sentimentService.classify(body.get("content")));
    }
}
