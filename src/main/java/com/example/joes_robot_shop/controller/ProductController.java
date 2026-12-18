package com.example.joes_robot_shop.controller;

import com.example.joes_robot_shop.entity.Beans.dataBean.ListProductDataBean;
import com.example.joes_robot_shop.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/")
    public ListProductDataBean listProduct(){
        return productService.getProductList();
    }
}
