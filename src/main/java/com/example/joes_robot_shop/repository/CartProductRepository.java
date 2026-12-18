package com.example.joes_robot_shop.repository;

import com.example.joes_robot_shop.entity.Cart;
import com.example.joes_robot_shop.entity.CartProduct;
import com.example.joes_robot_shop.model.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface CartProductRepository extends JpaRepository<CartProduct, UUID> {
    List<CartProduct> findAllByCart_Id(Long cart_id);

    List<Long> findAllProduct_uuidByCart_Id(Long cart_id);

// Les deux requetes sont pareils
//    @Query("select p.id, p.name,p.description, p.imageName,p.category,p.price,p.discount,cp.quantity " +
//            "from CartProduct cp , Product p, Cart c " +
//            "where cp.cart.uuid=c.uuid and cp.product.uuid=p.uuid " +
//            "and c.id=:cartId")
    @Query("select new com.example.joes_robot_shop.model.ProductModel(p.id,p.name,p.description,p.imageName,p.category,p.price,p.discount,cp.quantity) " +
            "from Product p join CartProduct cp on cp.product.uuid=p.uuid " +
            "join Cart c on c.uuid=cp.cart.uuid " +
            "where c.id=:cartId")
    List<ProductModel> getAllProductsInCart(@Param("cartId") Long cartId);
}
