package com.publicopinion.analysis.dto;

import java.util.Set;

public record RoleAssignRequest(Set<Long> roleIds) {
}
