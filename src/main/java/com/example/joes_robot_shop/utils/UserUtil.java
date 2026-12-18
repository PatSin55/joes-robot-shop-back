package com.example.joes_robot_shop.utils;

import com.example.joes_robot_shop.entity.User;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import com.example.joes_robot_shop.model.UserModel;
import com.example.joes_robot_shop.repository.UserRepository;
import com.example.joes_robot_shop.service.UserServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@AllArgsConstructor
public class UserUtil {


    public static UserModel fromUserToUserModel(User user){
        UserModel userModel = new UserModel();
        userModel.setEmail(user.getEmail());
        userModel.setId(user.getId());
        userModel.setFirstName(user.getFirstName());
        userModel.setLastName(user.getLastName());
        return userModel;
    }

    public static User fromUserModelToUser(UserModel userModel){
        User user = new User();
        user.setEmail(userModel.getEmail());
        user.setFirstName(userModel.getFirstName());
        user.setLastName(userModel.getLastName());
        user.setId(userModel.getId());
        return user;
    }

    // A verifier si je dois pas mettre ca direct dans IMPL
    public static User checkUserExist(Long id, UserRepository userRepository) throws EntityNotFoundException {
        return userRepository.findById(id).orElseThrow(
                () ->
                        EntityNotFoundException.createEntityNotFoundException(
                                id,
                                "Id",
                                UserServiceImpl.class,
                                "login"
                        )
        );
    }
}
