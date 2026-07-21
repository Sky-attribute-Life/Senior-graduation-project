package com.publicopinion.analysis.controller;

import com.publicopinion.analysis.dto.ApiResponse;
import com.publicopinion.analysis.service.SentimentService;
import com.publicopinion.analysis.service.VisualizationService;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/visualization")
public class VisualizationController {
    private final VisualizationService visualizationService;
    private final SentimentService sentimentService;

    public VisualizationController(VisualizationService visualizationService, SentimentService sentimentService) {
        this.visualizationService = visualizationService;
        this.sentimentService = sentimentService;
    }

    @GetMapping("/dashboard")
    public ApiResponse<Map<String, Object>> dashboard() {
        return ApiResponse.ok(visualizationService.dashboard());
    }

    @GetMapping("/sentiment-ratio")
    public ApiResponse<Map<String, Long>> ratio() {
        return ApiResponse.ok(sentimentService.sentimentRatio());
    }
}
