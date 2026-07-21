package com.publicopinion.analysis.repository;

import com.publicopinion.analysis.entity.OpinionData;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OpinionDataRepository extends JpaRepository<OpinionData, Long> {
    List<OpinionData> findByContentContainingOrKeywordContaining(String content, String keyword);
}
