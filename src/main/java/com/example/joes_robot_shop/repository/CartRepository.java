package com.example.joes_robot_shop.repository;

import com.example.joes_robot_shop.entity.Cart;
import com.example.joes_robot_shop.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CartRepository extends JpaRepository<Cart, UUID> {
    Optional<Cart> findById(Long id);

    Optional<Cart> findByUser_Id(Long userId);
}
