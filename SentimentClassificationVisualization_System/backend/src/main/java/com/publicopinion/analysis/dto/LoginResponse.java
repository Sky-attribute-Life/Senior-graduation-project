package com.publicopinion.analysis.dto;

import com.publicopinion.analysis.entity.SysUser;
import java.util.Set;

public record LoginResponse(String token, SysUser user, Set<String> permissions) {
}
