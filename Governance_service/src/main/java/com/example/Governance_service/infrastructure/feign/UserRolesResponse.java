package com.example.Governance_service.infrastructure.feign;

import java.util.List;

public class UserRolesResponse {
    private String userId;
    private List<String> roles;

    public UserRolesResponse() {}

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }
}
