package com.publicopinion.analysis.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sentiment_result")
public class SentimentResult {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long opinionDataId;
    @Column(length = 1000)
    private String content;
    private String sentiment;
    private Double score;
    private String keywords;
    private LocalDateTime analyzedAt = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getOpinionDataId() { return opinionDataId; }
    public void setOpinionDataId(Long opinionDataId) { this.opinionDataId = opinionDataId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getSentiment() { return sentiment; }
    public void setSentiment(String sentiment) { this.sentiment = sentiment; }
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    public String getKeywords() { return keywords; }
    public void setKeywords(String keywords) { this.keywords = keywords; }
    public LocalDateTime getAnalyzedAt() { return analyzedAt; }
    public void setAnalyzedAt(LocalDateTime analyzedAt) { this.analyzedAt = analyzedAt; }
}
