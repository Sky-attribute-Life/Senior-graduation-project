package com.publicopinion.analysis.repository;

import com.publicopinion.analysis.entity.DataSource;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataSourceRepository extends JpaRepository<DataSource, Long> {
}
