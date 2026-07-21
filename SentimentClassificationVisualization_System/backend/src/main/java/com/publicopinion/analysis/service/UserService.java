package com.publicopinion.analysis.service;

import com.publicopinion.analysis.dto.PasswordChangeRequest;
import com.publicopinion.analysis.dto.RoleAssignRequest;
import com.publicopinion.analysis.entity.SysRole;
import com.publicopinion.analysis.entity.SysUser;
import com.publicopinion.analysis.repository.SysRoleRepository;
import com.publicopinion.analysis.repository.SysUserRepository;
import java.util.HashSet;
import java.util.List;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService extends CrudService<SysUser> {
    private final SysUserRepository userRepository;
    private final SysRoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(SysUserRepository userRepository, SysRoleRepository roleRepository) {
        super(userRepository);
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public SysUser updateProfile(Long id, SysUser input) {
        SysUser user = get(id);
        user.setNickname(input.getNickname());
        user.setAvatar(input.getAvatar());
        user.setPhone(input.getPhone());
        user.setBio(input.getBio());
        return userRepository.save(user);
    }

    public void changePassword(Long id, PasswordChangeRequest request) {
        SysUser user = get(id);
        if (!passwordEncoder.matches(request.oldPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Old password is incorrect");
        }
        user.setPassword(passwordEncoder.encode(request.newPassword()));
        userRepository.save(user);
    }

    public SysUser assignRoles(Long id, RoleAssignRequest request) {
        SysUser user = get(id);
        List<SysRole> roles = roleRepository.findAllById(request.roleIds());
        user.setRoles(new HashSet<>(roles));
        return userRepository.save(user);
    }

    @Override
    public SysUser save(SysUser user) {
        if (user.getId() != null) {
            SysUser existing = get(user.getId());
            user.setPassword(existing.getPassword());
            user.setRoles(existing.getRoles());
            user.setCreatedAt(existing.getCreatedAt());
        } else if (user.getPassword() == null || user.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode("123456"));
        }
        return userRepository.save(user);
    }
}
