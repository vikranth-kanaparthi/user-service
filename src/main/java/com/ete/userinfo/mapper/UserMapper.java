package com.ete.userinfo.mapper;

import com.ete.userinfo.dto.UserDTO;
import com.ete.userinfo.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserDTO MapUserToUserDTO(User user);
    User MapUserDTOToUser(UserDTO userDTO);
}
