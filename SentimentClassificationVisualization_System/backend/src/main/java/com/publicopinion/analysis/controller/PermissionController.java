package com.publicopinion.analysis.controller;

import com.publicopinion.analysis.entity.SysPermission;
import com.publicopinion.analysis.service.PermissionService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/permissions")
public class PermissionController extends CrudController<SysPermission> {
    public PermissionController(PermissionService service) { super(service); }
}
