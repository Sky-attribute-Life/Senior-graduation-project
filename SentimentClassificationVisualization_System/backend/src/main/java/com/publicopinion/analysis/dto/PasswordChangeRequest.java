package com.publicopinion.analysis.dto;

public record PasswordChangeRequest(String oldPassword, String newPassword) {
}
