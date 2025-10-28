package com.ete.userinfo.service;

import com.ete.userinfo.dto.UserDTO;
import com.ete.userinfo.entity.User;
import com.ete.userinfo.mapper.UserMapper;
import com.ete.userinfo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;

    public UserDTO saveUserToDB(UserDTO userDTO) {
        User user = userRepo.save(UserMapper.INSTANCE.MapUserDTOToUser(userDTO));
        return UserMapper.INSTANCE.MapUserToUserDTO(user);
    }


    public ResponseEntity<UserDTO> getUserById(int userId) {
        Optional<User> user = userRepo.findById(userId);
        if (user.isPresent()) {
            return new ResponseEntity<>(UserMapper.INSTANCE.MapUserToUserDTO(user.get()), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
