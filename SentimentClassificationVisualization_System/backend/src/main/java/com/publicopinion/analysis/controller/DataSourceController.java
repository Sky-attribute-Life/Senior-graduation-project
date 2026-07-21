package com.publicopinion.analysis.controller;

import com.publicopinion.analysis.entity.DataSource;
import com.publicopinion.analysis.service.DataSourceService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/data-sources")
public class DataSourceController extends CrudController<DataSource> {
    public DataSourceController(DataSourceService service) { super(service); }
}
