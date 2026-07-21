package com.publicopinion.analysis.security;

import com.publicopinion.analysis.entity.SysUser;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class TokenStore {
    private final Map<String, SysUser> sessions = new ConcurrentHashMap<>();

    public String create(SysUser user) {
        String token = UUID.randomUUID().toString().replace("-", "");
        sessions.put(token, user);
        return token;
    }

    public Optional<SysUser> find(String token) {
        return Optional.ofNullable(sessions.get(token));
    }

    public void remove(String token) {
        sessions.remove(token);
    }
}
