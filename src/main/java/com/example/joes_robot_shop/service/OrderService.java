package com.example.joes_robot_shop.service;

import com.example.joes_robot_shop.entity.Beans.dataBean.AddOrderDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.ListOrdersOfUserDataBean;
import com.example.joes_robot_shop.entity.Beans.inBean.AddOrderInBean;
import com.example.joes_robot_shop.entity.Beans.inBean.ListOrdersOfUserInBean;
import com.example.joes_robot_shop.entity.Order;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import jakarta.transaction.Transactional;

public interface OrderService {
    @Transactional
    public AddOrderDataBean saveOrder(AddOrderInBean addOrderInBean) throws EntityNotFoundException;

    public ListOrdersOfUserDataBean listOrders (ListOrdersOfUserInBean listOrdersOfUserInBean) throws EntityNotFoundException;

    public Order save(Order order);
}
