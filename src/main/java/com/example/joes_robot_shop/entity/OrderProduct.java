package com.example.joes_robot_shop.entity;

import com.example.joes_robot_shop.utils.Utils;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name =  "\"Order_products\"")
@Getter
@Setter
@NoArgsConstructor
public class OrderProduct {

    @EmbeddedId //Id composite avec les deux clés
    private OrderProductId id = new OrderProductId();

    @ManyToOne
    @JoinColumn(name = "order_oid")
    @MapsId("order_id") // Nom de l'id correspondant dans OrderProductId
    @JsonBackReference
    private Order order;

    @ManyToOne
    @MapsId("product_id")
    @JsonBackReference
    private Product product;

    @Column
    private int quantity;

    public OrderProduct(Order order, Product product, int quantity) {
        this.order = order;
        this.product = product;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "OrderProduct{" +
                "id=" + id +
                ", quantity=" + quantity +
                '}';
    }
}
