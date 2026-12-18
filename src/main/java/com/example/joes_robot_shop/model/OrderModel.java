package com.example.joes_robot_shop.model;

import com.example.joes_robot_shop.entity.Product;
import com.example.joes_robot_shop.entity.User;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderModel {

    private Long id;
    private String orderNum;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
//    private UserModel user;
    private List<ProductModel> products = new ArrayList<>();
//    private Map<Integer,Product> productMap = new HashMap<>();

}
