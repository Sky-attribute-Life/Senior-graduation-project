package com.publicopinion.analysis.service;

import com.publicopinion.analysis.entity.DataSource;
import com.publicopinion.analysis.repository.DataSourceRepository;
import org.springframework.stereotype.Service;

@Service
public class DataSourceService extends CrudService<DataSource> {
    public DataSourceService(DataSourceRepository repository) { super(repository); }
}
