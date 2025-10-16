package com.neosoft.admin.service;

import com.neosoft.admin.dto.ExamDTO;
import com.neosoft.admin.dto.StudentDTO;
import com.neosoft.admin.dto.TeacherDTO;
import com.neosoft.admin.dto.UserDTO;
import com.neosoft.admin.entity.Student;
import com.neosoft.admin.entity.User;
import com.neosoft.admin.mapper.StudentMapper;
import com.neosoft.admin.mapper.UserMapper;
import com.neosoft.admin.repository.StudentRepository;
import com.neosoft.admin.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final StudentMapper studentMapper;
    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void createUser(UserDTO userDTO) {
        User user = userMapper.toUser(userDTO);
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        user.setPassword(encodedPassword);
        userRepository.save(user);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        List<User> userList = userRepository.findAll();
        return userMapper.toUserDtoList(userList);

    }

    @Override
    public void createStudent(StudentDTO studentDTO) {
        studentRepository.save(studentMapper.toStudent(studentDTO));

    }

    @Override
    public void createTeacher(TeacherDTO teacherDTO) {

    }

    @Override
    public void scheduleExam(ExamDTO examDTO) {

    }

    @Override
    public List<ExamDTO> getAllExams() {
        return List.of();
    }

    @Override
    public void deleteUser(Long id) {

    }

    @Override
    public void updateUser(Long id, UserDTO userDTO) {

    }
}
