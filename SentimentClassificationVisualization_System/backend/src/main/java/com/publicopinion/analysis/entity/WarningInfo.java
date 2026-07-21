package com.publicopinion.analysis.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "warning_info")
public class WarningInfo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String warningType;
    private String level;
    @Column(length = 1000)
    private String relatedText;
    private String status = "PENDING";
    private LocalDateTime warningTime = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getWarningType() { return warningType; }
    public void setWarningType(String warningType) { this.warningType = warningType; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public String getRelatedText() { return relatedText; }
    public void setRelatedText(String relatedText) { this.relatedText = relatedText; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getWarningTime() { return warningTime; }
    public void setWarningTime(LocalDateTime warningTime) { this.warningTime = warningTime; }
}
