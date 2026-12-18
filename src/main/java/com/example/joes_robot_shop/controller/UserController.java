package com.example.joes_robot_shop.controller;

import com.example.joes_robot_shop.entity.Beans.dataBean.GetUserByIdDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.LoginDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.RegisterDataBean;
import com.example.joes_robot_shop.entity.Beans.inBean.GetUserByIdInBean;
import com.example.joes_robot_shop.entity.Beans.inBean.LoginInBean;
import com.example.joes_robot_shop.entity.Beans.inBean.RegisterInBean;
import com.example.joes_robot_shop.exception.EntityAlreadyExistException;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import com.example.joes_robot_shop.model.UserModel;
import com.example.joes_robot_shop.service.UserService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/user/")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("register")
    //Mettre des responseEntity
    public RegisterDataBean register(@RequestBody RegisterInBean registerInBean) throws EntityAlreadyExistException {
        return userService.register(registerInBean);
    }

    @PostMapping("login")
    public LoginDataBean login(@RequestBody LoginInBean loginInBean) throws EntityNotFoundException {
        return userService.login(loginInBean);
    }

    @PostMapping("getUser")
    public ResponseEntity<GetUserByIdDataBean> getUserById(@RequestBody GetUserByIdInBean getUserByIdInBean) throws EntityNotFoundException{
        return ResponseEntity.ok(userService.getUserById(getUserByIdInBean));
    }
}
