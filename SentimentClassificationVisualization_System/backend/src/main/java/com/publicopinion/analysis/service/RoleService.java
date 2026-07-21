package com.publicopinion.analysis.service;

import com.publicopinion.analysis.entity.SysRole;
import com.publicopinion.analysis.repository.SysRoleRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleService extends CrudService<SysRole> {
    public RoleService(SysRoleRepository repository) { super(repository); }
}
