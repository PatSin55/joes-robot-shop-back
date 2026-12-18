package com.example.joes_robot_shop.entity;

import com.example.joes_robot_shop.utils.Utils;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "\"Order\"")
@Data
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(nullable = false, unique = true)
    private Long id;

    @Column(nullable = false, unique = true)
    private UUID orderNum;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "user_uiid")
    @JsonManagedReference
    private User user;

    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<OrderProduct> products = new ArrayList<>();

    @PrePersist
    public void initCode() {
        this.id = Utils.randomid();
        this.orderNum = UUID.randomUUID();
    }

    public void updateProducts(List<OrderProduct> products){
        this.products.clear();
        this.products.addAll(products);
    }

    public void addProduct(Product product, int qty){
        OrderProduct orderProduct = new OrderProduct(this,product,qty);
        products.add(orderProduct);
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", orderNum=" + orderNum +
                ", user=" + user +
                ", products=" + products +
                '}';
    }
}
