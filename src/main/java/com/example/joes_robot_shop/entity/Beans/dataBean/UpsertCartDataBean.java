package com.example.joes_robot_shop.entity.Beans.dataBean;

import com.example.joes_robot_shop.model.CartModel;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class UpsertCartDataBean {
    private CartModel cartModel;

    public UpsertCartDataBean(CartModel cartModel) {
        this.cartModel = cartModel;
    }
}
