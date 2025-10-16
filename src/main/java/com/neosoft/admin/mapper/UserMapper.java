package com.neosoft.admin.mapper;

import com.neosoft.admin.dto.UserDTO;

import com.neosoft.admin.entity.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDTO userToUserDTO(User user);
    User toUser(UserDTO userDTO);

    List<UserDTO> toUserDtoList(List<User> userList);
}
