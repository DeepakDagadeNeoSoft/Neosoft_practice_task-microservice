package com.neosoft.admin.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class StudentDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String course;
}
