package com.example.joes_robot_shop.entity.Beans.dataBean;

import com.example.joes_robot_shop.model.OrderModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ListOrdersOfUserDataBean {
    List<OrderModel> orders;
}
