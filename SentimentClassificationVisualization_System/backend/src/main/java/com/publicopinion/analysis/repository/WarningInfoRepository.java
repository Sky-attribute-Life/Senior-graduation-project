package com.publicopinion.analysis.repository;

import com.publicopinion.analysis.entity.WarningInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WarningInfoRepository extends JpaRepository<WarningInfo, Long> {
}
