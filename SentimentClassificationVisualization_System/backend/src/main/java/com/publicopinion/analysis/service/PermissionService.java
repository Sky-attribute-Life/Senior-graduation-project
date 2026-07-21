package com.publicopinion.analysis.service;

import com.publicopinion.analysis.entity.SysPermission;
import com.publicopinion.analysis.repository.SysPermissionRepository;
import org.springframework.stereotype.Service;

@Service
public class PermissionService extends CrudService<SysPermission> {
    public PermissionService(SysPermissionRepository repository) { super(repository); }
}
