package com.publicopinion.analysis.service;

import com.publicopinion.analysis.dto.RolePermissionRequest;
import com.publicopinion.analysis.entity.SysPermission;
import com.publicopinion.analysis.entity.SysRole;
import com.publicopinion.analysis.repository.SysPermissionRepository;
import com.publicopinion.analysis.repository.SysRoleRepository;
import java.util.HashSet;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RolePermissionService {
    private final SysRoleRepository roleRepository;
    private final SysPermissionRepository permissionRepository;

    public RolePermissionService(SysRoleRepository roleRepository, SysPermissionRepository permissionRepository) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    public SysRole assignPermissions(Long roleId, RolePermissionRequest request) {
        SysRole role = roleRepository.findById(roleId).orElseThrow(() -> new IllegalArgumentException("Role not found"));
        List<SysPermission> permissions = permissionRepository.findAllById(request.permissionIds());
        role.setPermissions(new HashSet<>(permissions));
        return roleRepository.save(role);
    }
}
