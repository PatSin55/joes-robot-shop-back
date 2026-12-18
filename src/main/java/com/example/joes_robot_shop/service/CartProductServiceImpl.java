package com.example.joes_robot_shop.service;

import com.example.joes_robot_shop.entity.Cart;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import com.example.joes_robot_shop.model.ProductModel;
import com.example.joes_robot_shop.repository.CartProductRepository;
import com.example.joes_robot_shop.repository.CartRepository;
import com.example.joes_robot_shop.utils.Utils;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CartProductServiceImpl implements CartProductService{

    private final CartProductRepository cartProductRepository;

    private final CartRepository cartRepository;
    @Override
    public List<ProductModel> getAllProductsInCart(Long cartId) throws EntityNotFoundException {
        Cart cart = Utils.checkEntityExistInDb(cartId,cartRepository::findById,"cartId", CartServiceImpl.class,"getAllProductsInCart");
        return cartProductRepository.getAllProductsInCart(cart.getId());
    }
}
