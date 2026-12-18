package com.example.joes_robot_shop.utils;

import com.example.joes_robot_shop.entity.CategoryEnum;
import com.example.joes_robot_shop.entity.Product;
import com.example.joes_robot_shop.model.ProductModel;

public class ProductUtil {

    public static ProductModel fromProductToProductModel(Product product){
        ProductModel productModel = new ProductModel();
        productModel.setId(product.getId());
        productModel.setName(product.getName());
        productModel.setCategory(product.getCategory().name().toUpperCase());
        productModel.setImageName(product.getImageName());
        productModel.setPrice(product.getPrice());
        productModel.setDiscount(product.getDiscount());
        productModel.setDescription(product.getDescription());
        return productModel;
    }

    public static ProductModel fromProductToProductModel(Product product, int qty){
        ProductModel productModel =  fromProductToProductModel(product);
        productModel.setQuantity(qty);
        return productModel;
    }

    public static Product fromProductModelToProduct(ProductModel productModel){
        Product product = new Product();
        product.setId(productModel.getId());
        product.setName(productModel.getName());
        product.setCategory(getCategoryFromString(productModel.getCategory()));
        product.setImageName(productModel.getImageName());
        product.setPrice(productModel.getPrice());
        product.setDescription(productModel.getDescription());
        return product;
    }

    public static CategoryEnum getCategoryFromString(String s){
        for (CategoryEnum cat: CategoryEnum.values()){
            if (cat.name().equalsIgnoreCase(s)){
                return cat;
            }
        }
        return CategoryEnum.UNKNOWN;
    }


}
