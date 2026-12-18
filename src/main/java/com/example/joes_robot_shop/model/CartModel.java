package com.example.joes_robot_shop.model;

import com.example.joes_robot_shop.entity.Product;
import com.example.joes_robot_shop.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartModel {
//    private UserModel userModel;
    private Long id;
    private List<ProductModel> products = new ArrayList<>();
//    private Map<Integer,Product> productMap = new HashMap<>();
}
