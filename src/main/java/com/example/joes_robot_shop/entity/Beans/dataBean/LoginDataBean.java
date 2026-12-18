package com.example.joes_robot_shop.entity.Beans.dataBean;

import com.example.joes_robot_shop.entity.User;
import com.example.joes_robot_shop.model.CartModel;
import com.example.joes_robot_shop.model.UserModel;
import lombok.Data;

@Data
public class LoginDataBean {
    private UserModel userModel;

    //Renvoyer aussi un cart lors du login?
    private CartModel cartModel;
}
