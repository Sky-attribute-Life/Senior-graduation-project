package com.publicopinion.analysis.dto;

import java.util.Set;

public record RolePermissionRequest(Set<Long> permissionIds) {
}
