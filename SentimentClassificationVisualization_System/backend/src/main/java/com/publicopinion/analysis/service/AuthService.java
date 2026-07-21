package com.publicopinion.analysis.service;

import com.publicopinion.analysis.dto.LoginRequest;
import com.publicopinion.analysis.dto.LoginResponse;
import com.publicopinion.analysis.dto.RegisterRequest;
import com.publicopinion.analysis.entity.SysPermission;
import com.publicopinion.analysis.entity.SysRole;
import com.publicopinion.analysis.entity.SysUser;
import com.publicopinion.analysis.repository.SysRoleRepository;
import com.publicopinion.analysis.repository.SysUserRepository;
import com.publicopinion.analysis.security.TokenStore;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final SysUserRepository userRepository;
    private final SysRoleRepository roleRepository;
    private final TokenStore tokenStore;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(SysUserRepository userRepository, SysRoleRepository roleRepository, TokenStore tokenStore) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.tokenStore = tokenStore;
    }

    public SysUser register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username already exists");
        }
        SysRole userRole = roleRepository.findByCode("USER").orElseThrow(() -> new IllegalStateException("Default role USER missing"));
        SysUser user = new SysUser();
        user.setUsername(request.username());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setNickname(request.nickname() == null ? request.username() : request.nickname());
        user.setPhone(request.phone());
        user.getRoles().add(userRole);
        return userRepository.save(user);
    }

    public LoginResponse login(LoginRequest request) {
        SysUser user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));
        boolean passwordMatched = user.getPassword().startsWith("$2")
                ? passwordEncoder.matches(request.password(), user.getPassword())
                : request.password().equals(user.getPassword());
        if (!"ACTIVE".equals(user.getStatus()) || !passwordMatched) {
            throw new IllegalArgumentException("Invalid username or password");
        }
        String token = tokenStore.create(user);
        Set<String> permissions = user.getRoles().stream()
                .flatMap(role -> role.getPermissions().stream())
                .map(SysPermission::getCode)
                .collect(Collectors.toSet());
        return new LoginResponse(token, user, permissions);
    }
}
