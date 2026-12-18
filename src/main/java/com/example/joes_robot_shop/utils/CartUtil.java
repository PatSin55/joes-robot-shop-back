package com.example.joes_robot_shop.utils;

import com.example.joes_robot_shop.entity.Cart;
import com.example.joes_robot_shop.entity.CartProduct;
import com.example.joes_robot_shop.model.CartModel;
import com.example.joes_robot_shop.model.ProductModel;
import com.example.joes_robot_shop.repository.CartProductRepository;
import com.example.joes_robot_shop.service.CartService;

import java.util.ArrayList;
import java.util.List;

public class CartUtil {

    public static CartModel fromCartToCartModel(Cart cart, List<ProductModel> productModels){
        CartModel cartModel = new CartModel();
        cartModel.setId(cart.getId());
//        cartModel.setUserModel(UserUtil.fromUserToUserModel(cart.getUser()));
        cartModel.setProducts(productModels);
        return cartModel;
    }

    public static CartModel fromCartToCartModel(Cart cart){
        CartModel cartModel = new CartModel();
        cartModel.setId(cart.getId());
        ProductModel productModel;
        List<ProductModel> productModelList = new ArrayList<>();
        for(CartProduct cartProduct: cart.getCartProducts()){
            productModel = ProductUtil.fromProductToProductModel(cartProduct.getProduct(),cartProduct.getQuantity());
            productModelList.add(productModel);
        }
        cartModel.setProducts(productModelList);
        return cartModel;
    }

}
