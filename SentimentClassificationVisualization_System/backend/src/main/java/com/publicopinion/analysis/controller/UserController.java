package com.publicopinion.analysis.controller;

import com.publicopinion.analysis.dto.ApiResponse;
import com.publicopinion.analysis.dto.PasswordChangeRequest;
import com.publicopinion.analysis.dto.RoleAssignRequest;
import com.publicopinion.analysis.entity.SysUser;
import com.publicopinion.analysis.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController extends CrudController<SysUser> {
    private final UserService userService;

    public UserController(UserService userService) {
        super(userService);
        this.userService = userService;
    }

    @PutMapping("/{id}/profile")
    public ApiResponse<SysUser> updateProfile(@PathVariable Long id, @RequestBody SysUser user) {
        return ApiResponse.ok(userService.updateProfile(id, user));
    }

    @PutMapping("/{id}/password")
    public ApiResponse<Void> changePassword(@PathVariable Long id, @RequestBody PasswordChangeRequest request) {
        userService.changePassword(id, request);
        return ApiResponse.ok(null);
    }

    @PutMapping("/{id}/roles")
    public ApiResponse<SysUser> assignRoles(@PathVariable Long id, @RequestBody RoleAssignRequest request) {
        return ApiResponse.ok(userService.assignRoles(id, request));
    }
}
