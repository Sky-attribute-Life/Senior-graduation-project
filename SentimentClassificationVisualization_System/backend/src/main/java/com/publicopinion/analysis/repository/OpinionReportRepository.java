package com.publicopinion.analysis.repository;

import com.publicopinion.analysis.entity.OpinionReport;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OpinionReportRepository extends JpaRepository<OpinionReport, Long> {
    List<OpinionReport> findByTitleContainingOrContentContainingOrSentimentContaining(String title, String content, String sentiment);
}
