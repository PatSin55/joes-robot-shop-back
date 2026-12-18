package com.example.joes_robot_shop.entity.Beans.dataBean;

import com.example.joes_robot_shop.model.CartModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetCartByUserIdDataBean {

    private CartModel cartModel;
}
