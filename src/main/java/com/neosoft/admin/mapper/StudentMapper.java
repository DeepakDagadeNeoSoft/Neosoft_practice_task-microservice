package com.neosoft.admin.mapper;

import ch.qos.logback.core.model.ComponentModel;
import com.neosoft.admin.dto.StudentDTO;
import com.neosoft.admin.dto.UserDTO;
import com.neosoft.admin.entity.Student;
import com.neosoft.admin.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel="spring")
public interface StudentMapper {
Student toStudent(StudentDTO studentDTO);

}
