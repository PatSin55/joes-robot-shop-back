package com.example.joes_robot_shop.entity.Beans.inBean;

import com.example.joes_robot_shop.model.OrderModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddOrderInBean {
    private OrderModel orderModel;
    private Long userId;
}
