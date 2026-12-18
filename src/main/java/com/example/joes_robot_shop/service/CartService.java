package com.example.joes_robot_shop.service;

import com.example.joes_robot_shop.entity.Beans.dataBean.GetCartByUserIdDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.GetUserByIdDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.UpsertCartDataBean;
import com.example.joes_robot_shop.entity.Beans.inBean.*;
import com.example.joes_robot_shop.entity.Cart;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import com.example.joes_robot_shop.model.CartModel;
import jakarta.transaction.Transactional;

import java.util.Optional;

public interface CartService {
    CartModel save(SaveCartInBean saveCartInBean) throws EntityNotFoundException;

    CartModel getUserCart(GetUserCartInBean getUserCartInBean);

    @Transactional
    UpsertCartDataBean upsertCart(UpsetCartInBean upsetCartInBean) throws EntityNotFoundException;

    GetCartByUserIdDataBean getCartByUserId(GetCartByUserIdInBean getUserByIdInBean) throws EntityNotFoundException;
    Optional<Cart> getCartById(Long id);
}
