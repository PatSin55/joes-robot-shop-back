package com.example.joes_robot_shop.entity.Beans.inBean;

import com.example.joes_robot_shop.model.CartModel;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpsetCartInBean {
    private Long userId;
    private CartModel cartModel;
}
