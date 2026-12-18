package com.example.joes_robot_shop.model;

import com.example.joes_robot_shop.entity.CategoryEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductModel {
    private Long id;
    private String name;
    private String description;
    private String imageName;
    private String category;
    private double price;
    private double discount;
    // Quand on use le model dans un cart ou une commande on rempli ici
    private int quantity;

    public ProductModel(Long id, String name, String description, String imageName, String category, double price, double discount) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imageName = imageName;
        this.category = category;
        this.price = price;
        this.discount = discount;
    }

    public ProductModel(Long id, String name, String description, String imageName, CategoryEnum category, double price, double discount, int quantity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imageName = imageName;
        this.category = category.name();
        this.price = price;
        this.discount = discount;
        this.quantity = quantity;
    }
}
