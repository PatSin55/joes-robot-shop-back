package com.example.joes_robot_shop.repository;

import com.example.joes_robot_shop.entity.Order;
import com.example.joes_robot_shop.model.OrderModel;
import com.example.joes_robot_shop.model.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {

    Optional<Order> findById(Long id);

    List<Order> findAllByUser_IdOrderByCreatedAtDesc(Long userId);

    @Query("select new com.example.joes_robot_shop.model.ProductModel(p.id,p.name,p.description,p.imageName,p.category,p.price,p.discount,op.quantity) " +
            "from Product p join OrderProduct op on op.product.uuid=p.uuid " +
            "join Order o on o.uuid=op.order.uuid " +
            "where o.id=:orderId")
    List<ProductModel> getAllProductOfAnOrder(@Param("orderId") Long orderId);

//    @Query("select new com.example.joes_robot_shop.model.OrderModel(o.id,o.orderNum,new com.example.joes_robot_shop.model.ProductModel(p.id,p.name,p.description,p.imageName,p.category,p.price,p.discount,op.quantity)) " +
//            "from Product p join OrderProduct op on op.product.uuid=p.uuid " +
//            "join Order o on o.uuid=op.order.uuid " +
//            "join User u on u.uuid=o.user.uuid " +
//            "where u.id=:userId")
//    List<ProductModel> getAllOrderOfUSer(@Param("userId") Long userId);
}
