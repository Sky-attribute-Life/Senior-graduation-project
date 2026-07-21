package com.publicopinion.analysis.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "warning_rule")
public class WarningRule {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String keywords;
    private Double negativeRatioThreshold;
    private Integer growthThreshold;
    private Boolean enabled = true;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getKeywords() { return keywords; }
    public void setKeywords(String keywords) { this.keywords = keywords; }
    public Double getNegativeRatioThreshold() { return negativeRatioThreshold; }
    public void setNegativeRatioThreshold(Double negativeRatioThreshold) { this.negativeRatioThreshold = negativeRatioThreshold; }
    public Integer getGrowthThreshold() { return growthThreshold; }
    public void setGrowthThreshold(Integer growthThreshold) { this.growthThreshold = growthThreshold; }
    public Boolean getEnabled() { return enabled; }
    public void setEnabled(Boolean enabled) { this.enabled = enabled; }
}
