package com.example.joes_robot_shop.controller;

import com.example.joes_robot_shop.entity.Beans.dataBean.GetCartByUserIdDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.UpsertCartDataBean;
import com.example.joes_robot_shop.entity.Beans.inBean.GetCartByUserIdInBean;
import com.example.joes_robot_shop.entity.Beans.inBean.UpsetCartInBean;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import com.example.joes_robot_shop.service.CartService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(("api/cart"))
@AllArgsConstructor
public class CartController {

    private CartService cartService;

    @PostMapping("/upsert")
    public ResponseEntity<UpsertCartDataBean> upsert(@RequestBody UpsetCartInBean upsetCartInBean) throws EntityNotFoundException {
        try{
            return ResponseEntity.ok(cartService.upsertCart(upsetCartInBean));
        }
        catch (EntityNotFoundException e){
            return ResponseEntity.badRequest().build();
        }

    }

    @PostMapping("/getCartByUser")
    public ResponseEntity<GetCartByUserIdDataBean> getCartByUserId(@RequestBody GetCartByUserIdInBean getCartByUserIdInBean) throws EntityNotFoundException {
        return ResponseEntity.ok(cartService.getCartByUserId(getCartByUserIdInBean));
    }
}
