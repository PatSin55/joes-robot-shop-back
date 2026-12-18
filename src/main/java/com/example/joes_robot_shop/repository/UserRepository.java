package com.example.joes_robot_shop.repository;

import com.example.joes_robot_shop.entity.Product;
import com.example.joes_robot_shop.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findById(Long id);
    void deleteById(Long id);

    Optional<User> findByEmail(String email);

    @Query("select u.email  from User u")
    List<String> userEmails();

}
