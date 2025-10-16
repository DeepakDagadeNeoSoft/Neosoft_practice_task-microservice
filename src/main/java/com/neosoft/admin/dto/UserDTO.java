package com.neosoft.admin.dto;

import com.neosoft.admin.enums.Role;
import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private String password;
    private String roleName;
}
