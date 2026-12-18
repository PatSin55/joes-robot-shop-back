package com.example.joes_robot_shop.entity.Beans.dataBean;

import com.example.joes_robot_shop.entity.User;
import com.example.joes_robot_shop.model.CartModel;
import com.example.joes_robot_shop.model.UserModel;
import lombok.Data;

@Data
public class RegisterDataBean {

    private UserModel userModel;

    private CartModel cartModel;
}
