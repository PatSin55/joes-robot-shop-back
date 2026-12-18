package com.example.joes_robot_shop.entity;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.UUID;

@Embeddable
public class OrderProductId implements Serializable {

    private UUID product_id;

    private UUID order_id;
}
