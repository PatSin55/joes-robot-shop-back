package com.example.joes_robot_shop.entity;

import com.example.joes_robot_shop.utils.Utils;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "\"Cart\"")
@Getter
@Setter
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(nullable = false, unique = true)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    @JsonManagedReference
    private User user;

//    @ManyToMany
//    @JoinTable(name = "T_Cart_Products",
//                joinColumns = @JoinColumn(name = "id_cart"),
//                inverseJoinColumns = @JoinColumn(name = "id_product"))
//    private List<Products> products;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true) // string du mappedBy = nom de l'attribut correspondant dans l'autre table
    // avec orphanRemoval quand je delie un cart du produit, la ligne dans cartProd est supprimé
    @JsonManagedReference
    private List<CartProduct> cartProducts = new ArrayList<>();

    @PrePersist
    public void initCode() {
        this.id = Utils.randomid();
    }

    //Helper //Ne pas utiliser dans l'appli, pas Ideal  si le product est déja la
    public void addProduct(Product product, int qty){
        CartProduct cartProduct = new CartProduct(this,product,qty);
        cartProducts.add(cartProduct);
    }

    public void updateUser(User user){
        user.setCart(this);
        this.user = user;
    }

    public void clearCartProducts() {
        cartProducts.clear();
    }

    public void updateProducts(List<CartProduct> products){
        clearCartProducts();
        cartProducts.addAll(products);
    }


}
