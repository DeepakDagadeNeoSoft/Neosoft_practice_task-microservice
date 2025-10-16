package com.neosoft.admin.dto;

import io.jsonwebtoken.Claims;
import lombok.Builder;
import lombok.Data;
@Builder
@Data
public class JwtResponse {
    private String jwtToken;
    private String username;
}
