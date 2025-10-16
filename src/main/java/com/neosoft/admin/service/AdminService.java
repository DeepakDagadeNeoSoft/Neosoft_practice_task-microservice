package com.neosoft.admin.service;

import com.neosoft.admin.dto.ExamDTO;
import com.neosoft.admin.dto.StudentDTO;
import com.neosoft.admin.dto.TeacherDTO;
import com.neosoft.admin.dto.UserDTO;

import java.util.List;

public interface AdminService {
    void createUser(UserDTO userDTO);

    List<UserDTO> getAllUsers();

    void createStudent(StudentDTO studentDTO);

    void createTeacher(TeacherDTO teacherDTO);

    void scheduleExam(ExamDTO examDTO);

    List<ExamDTO> getAllExams();

    void deleteUser(Long id);

    void updateUser(Long id, UserDTO userDTO);
}
