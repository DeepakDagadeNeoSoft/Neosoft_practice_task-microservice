package com.neosoft.admin.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ConfigurationProperties(prefix = "security")
public class RoleEndpointProperties {
    private Map<String, String> roleEndpoints;

    public Map<String, String> getRoleEndpoints() {
        return roleEndpoints;
    }

    public void setRoleEndpoints(Map<String, String> roleEndpoints) {
        this.roleEndpoints = roleEndpoints;
    }
}
