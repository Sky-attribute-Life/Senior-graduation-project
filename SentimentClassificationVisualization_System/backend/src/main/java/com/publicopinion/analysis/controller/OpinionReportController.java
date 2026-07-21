package com.publicopinion.analysis.controller;

import com.publicopinion.analysis.entity.OpinionReport;
import com.publicopinion.analysis.service.OpinionReportService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/opinion-reports")
public class OpinionReportController extends CrudController<OpinionReport> {
    public OpinionReportController(OpinionReportService service) { super(service); }
}
