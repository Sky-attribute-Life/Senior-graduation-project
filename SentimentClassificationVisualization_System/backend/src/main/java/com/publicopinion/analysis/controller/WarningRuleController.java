package com.publicopinion.analysis.controller;

import com.publicopinion.analysis.entity.WarningRule;
import com.publicopinion.analysis.service.WarningRuleService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/warning-rules")
public class WarningRuleController extends CrudController<WarningRule> {
    public WarningRuleController(WarningRuleService service) { super(service); }
}
