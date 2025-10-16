package com.neosoft.admin.dto;

import lombok.Data;

@Data
public class JwtRequest {
    private String email;
    private String password;
}
