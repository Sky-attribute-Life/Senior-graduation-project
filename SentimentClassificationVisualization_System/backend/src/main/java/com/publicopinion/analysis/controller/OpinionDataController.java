package com.publicopinion.analysis.controller;

import com.publicopinion.analysis.entity.OpinionData;
import com.publicopinion.analysis.service.OpinionDataService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/opinion-data")
public class OpinionDataController extends CrudController<OpinionData> {
    public OpinionDataController(OpinionDataService service) { super(service); }
}
