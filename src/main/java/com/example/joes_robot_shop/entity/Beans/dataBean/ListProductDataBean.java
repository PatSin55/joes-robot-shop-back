package com.example.joes_robot_shop.entity.Beans.dataBean;

import com.example.joes_robot_shop.model.ProductModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ListProductDataBean {
    List<ProductModel> products = new ArrayList<>();

}
