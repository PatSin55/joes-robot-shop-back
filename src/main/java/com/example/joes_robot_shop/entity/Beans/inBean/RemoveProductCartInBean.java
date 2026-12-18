package com.example.joes_robot_shop.entity.Beans.inBean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RemoveProductCartInBean {
    private Long idUser;
    private Long idProduct;
    private Long idCart;
}
