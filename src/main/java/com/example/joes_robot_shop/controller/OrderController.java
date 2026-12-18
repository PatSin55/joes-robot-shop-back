package com.example.joes_robot_shop.controller;

import com.example.joes_robot_shop.entity.Beans.dataBean.AddOrderDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.ListOrdersOfUserDataBean;
import com.example.joes_robot_shop.entity.Beans.inBean.AddOrderInBean;
import com.example.joes_robot_shop.entity.Beans.inBean.ListOrdersOfUserInBean;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import com.example.joes_robot_shop.service.OrderService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/order")
@AllArgsConstructor
public class OrderController {

    private OrderService orderService;

    @PostMapping("/list")
    public ResponseEntity<ListOrdersOfUserDataBean> listOrders(@RequestBody ListOrdersOfUserInBean listOrdersOfUserInBean) throws EntityNotFoundException {
            return ResponseEntity.ok(orderService.listOrders(listOrdersOfUserInBean));
    }

    @PostMapping("/save")
    public ResponseEntity<AddOrderDataBean> save(@RequestBody AddOrderInBean addOrderInBean) throws EntityNotFoundException {
            return ResponseEntity.ok(orderService.saveOrder(addOrderInBean));
    }
}
