package com.publicopinion.analysis.controller;

import com.publicopinion.analysis.entity.WarningInfo;
import com.publicopinion.analysis.service.WarningInfoService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/warning-info")
public class WarningInfoController extends CrudController<WarningInfo> {
    public WarningInfoController(WarningInfoService service) { super(service); }
}
