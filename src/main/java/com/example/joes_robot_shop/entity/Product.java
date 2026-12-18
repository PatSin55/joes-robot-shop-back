package com.example.joes_robot_shop.entity;

import com.example.joes_robot_shop.utils.Utils;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "\"Product\"")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(nullable = false, unique = true)
    private Long id;
    @Column
    private String name;
    @Column
    private String description;
    @Column
    private String imageName;
    @Column
    @Enumerated(EnumType.STRING)
    private CategoryEnum category;
    @Column
    private double price;
    @Column
    private double discount;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;


//    @ManyToMany
//    @JoinTable(name = "T_Cart_Products",
//            joinColumns = @JoinColumn(name = "id_product"),
//            inverseJoinColumns = @JoinColumn(name = "id_cart"))
//    private List<Cart> Carts;

    @OneToMany(mappedBy = "product")// nom de l'attribut correspondant dans l'autre table
    @JsonBackReference
    private List<CartProduct> carts = new ArrayList<>();

    @OneToMany(mappedBy = "product") // nom de l'attribut correspondant dans l'autre table
    @JsonBackReference
    private List<OrderProduct> orders = new ArrayList<>();

    @PrePersist
    public void initCode() {
        this.id = Utils.randomid();
    }

}
