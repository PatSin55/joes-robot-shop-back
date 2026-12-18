package com.example.joes_robot_shop.model;

import com.example.joes_robot_shop.entity.CategoryEnum;
import com.example.joes_robot_shop.utils.ProductUtil;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductNameCat {

    private String name;
    @Enumerated(EnumType.STRING)
    private CategoryEnum category;

    public ProductNameCat(String name, String category) {
        this.name = name;
        this.category = ProductUtil.getCategoryFromString(category);
    }
}
