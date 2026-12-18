package com.example.joes_robot_shop.utils;

import com.example.joes_robot_shop.entity.Order;
import com.example.joes_robot_shop.entity.OrderProduct;
import com.example.joes_robot_shop.entity.User;
import com.example.joes_robot_shop.model.OrderModel;
import com.example.joes_robot_shop.model.ProductModel;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class OrderUtil {

    public static OrderModel fromOrderToOrderModel(Order order){
        OrderModel orderModel = new OrderModel();
        orderModel.setId(order.getId());
        orderModel.setOrderNum(order.getOrderNum().toString());
        orderModel.setCreatedAt(order.getCreatedAt());
        orderModel.setUpdatedAt(order.getUpdatedAt());
        ProductModel productModel;
        List<ProductModel> productModelList = new ArrayList<>();
        for(OrderProduct orderProduct :order.getProducts()){
            productModel = ProductUtil.fromProductToProductModel(orderProduct.getProduct(),orderProduct.getQuantity());
            productModelList.add(productModel);
        }
        orderModel.setProducts(productModelList);
        return orderModel;
    }

//    public static Order fromOrderModelToOrder(OrderModel orderModel){
//        Order order = new Order();
//        if (orderModel.getId()!= null){
//            order.setId(orderModel.getId());
//        }
//        order.setOrderNum(orderModel.getId()!=null?UUID.fromString(orderModel.getOrderNum()) :null);
//        List<OrderProduct> orderProducts = new ArrayList<>();
//
//    }
}
