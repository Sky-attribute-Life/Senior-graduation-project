package com.publicopinion.analysis.repository;

import com.publicopinion.analysis.entity.SentimentResult;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SentimentResultRepository extends JpaRepository<SentimentResult, Long> {
    long countBySentiment(String sentiment);

    @Query("select s.sentiment, count(s) from SentimentResult s group by s.sentiment")
    List<Object[]> countBySentimentGroup();

    @Query("select function('date_format', s.analyzedAt, '%Y-%m-%d'), count(s) from SentimentResult s group by function('date_format', s.analyzedAt, '%Y-%m-%d') order by function('date_format', s.analyzedAt, '%Y-%m-%d')")
    List<Object[]> trendByDay();
}
