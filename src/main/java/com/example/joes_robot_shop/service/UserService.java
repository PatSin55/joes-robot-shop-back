package com.example.joes_robot_shop.service;

import com.example.joes_robot_shop.entity.Beans.dataBean.GetUserByIdDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.LoginDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.RegisterDataBean;
import com.example.joes_robot_shop.entity.Beans.inBean.GetUserByIdInBean;
import com.example.joes_robot_shop.entity.Beans.inBean.LoginInBean;
import com.example.joes_robot_shop.entity.Beans.inBean.RegisterInBean;
import com.example.joes_robot_shop.entity.User;
import com.example.joes_robot_shop.exception.DatabaseActionException;
import com.example.joes_robot_shop.exception.EntityAlreadyExistException;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import com.example.joes_robot_shop.model.UserModel;

import java.util.List;
import java.util.Optional;

public interface UserService {

    List<User> getAllUsers();

    Optional<User> getUserById(Long id);

    User save(User user);

    void deleteUser(Long id);

    RegisterDataBean register(RegisterInBean registerInBean) throws EntityAlreadyExistException;

    LoginDataBean login(LoginInBean loginInBean) throws EntityNotFoundException;

    public List<User> addUserBatch(List<UserModel> usersToAdd) throws EntityAlreadyExistException, DatabaseActionException;

    public Optional<User> findUserByEmail(String email) throws EntityNotFoundException;

    GetUserByIdDataBean getUserById(GetUserByIdInBean getUserByIdInBean) throws EntityNotFoundException;
}
