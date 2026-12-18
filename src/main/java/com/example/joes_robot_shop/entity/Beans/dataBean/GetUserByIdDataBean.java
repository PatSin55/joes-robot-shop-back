package com.example.joes_robot_shop.entity.Beans.dataBean;

import com.example.joes_robot_shop.model.UserModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetUserByIdDataBean {
    private UserModel user;
}
