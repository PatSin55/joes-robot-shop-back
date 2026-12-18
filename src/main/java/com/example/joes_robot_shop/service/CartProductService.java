package com.example.joes_robot_shop.service;

import com.example.joes_robot_shop.exception.EntityNotFoundException;
import com.example.joes_robot_shop.model.ProductModel;

import java.util.List;

public interface CartProductService {

    List<ProductModel> getAllProductsInCart(Long cartId) throws EntityNotFoundException;
}
