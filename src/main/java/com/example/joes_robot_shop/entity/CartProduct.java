package com.example.joes_robot_shop.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "\"Cart_products\"")
@NoArgsConstructor
@Data
public class CartProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @ManyToOne
    @JsonBackReference
    private Cart cart;

    public CartProduct(Cart cart, Product product, int quantity) {
        this.cart = cart;
        this.product = product;
        this.quantity = quantity;
    }

    @ManyToOne
    @JsonBackReference
    private Product product;

    @Column
    private int quantity;

    @Override
    public String toString() {
        return "CartProduct{" +
                "uuid=" + uuid +
                ", quantity=" + quantity +
                '}';
    }

//    public void linkProductAndCart(Cart cart, Product product){
//        this.product = product;
//        this.cart = cart;
//        cart.s
//    }
}
