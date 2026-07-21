package com.publicopinion.analysis.controller;

import com.publicopinion.analysis.dto.ApiResponse;
import com.publicopinion.analysis.dto.RolePermissionRequest;
import com.publicopinion.analysis.entity.SysRole;
import com.publicopinion.analysis.service.RolePermissionService;
import com.publicopinion.analysis.service.RoleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/roles")
public class RoleController extends CrudController<SysRole> {
    private final RolePermissionService rolePermissionService;

    public RoleController(RoleService service, RolePermissionService rolePermissionService) {
        super(service);
        this.rolePermissionService = rolePermissionService;
    }

    @PutMapping("/{id}/permissions")
    public ApiResponse<SysRole> assignPermissions(@PathVariable Long id, @RequestBody RolePermissionRequest request) {
        return ApiResponse.ok(rolePermissionService.assignPermissions(id, request));
    }
}
