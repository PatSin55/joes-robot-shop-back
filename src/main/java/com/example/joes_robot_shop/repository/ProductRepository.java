package com.example.joes_robot_shop.repository;

import com.example.joes_robot_shop.entity.Product;
import com.example.joes_robot_shop.model.ProductNameCat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    Optional<Product> findById(Long id);
    void deleteById(Long id);

    @Query("select new com.example.joes_robot_shop.model.ProductNameCat(p.name,p.category) from Product p" )
    List<ProductNameCat> findAllNameAndCategory();

    List<Product> findAllByIdIn(List<Long> productsIds);
}
