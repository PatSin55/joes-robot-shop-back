package com.example.joes_robot_shop.service;

import com.example.joes_robot_shop.entity.Beans.dataBean.ListProductDataBean;
import com.example.joes_robot_shop.entity.Product;
import com.example.joes_robot_shop.exception.DatabaseActionException;
import com.example.joes_robot_shop.model.ProductModel;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> getAllProduct();

    Optional<Product> getProjectById(Long id);
    Product saveProduct(Product product);
    void deleteProduct(Long id);

    ListProductDataBean getProductList();
    @Transactional
    List<Product> addProductsBatch(List<ProductModel> productsToAdd) throws DatabaseActionException;

    List<Product> getAllProductsByIds(List<Long> productsIds);


}
