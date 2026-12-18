package com.example.joes_robot_shop;

import com.example.joes_robot_shop.entity.Cart;
import com.example.joes_robot_shop.entity.CartProduct;
import com.example.joes_robot_shop.entity.Product;
import com.example.joes_robot_shop.entity.User;
import com.example.joes_robot_shop.entity.Order;
import com.example.joes_robot_shop.exception.DatabaseActionException;
import com.example.joes_robot_shop.exception.EntityAlreadyExistException;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import com.example.joes_robot_shop.model.ProductModel;
import com.example.joes_robot_shop.model.UserModel;
import com.example.joes_robot_shop.repository.CartRepository;
import com.example.joes_robot_shop.repository.ProductRepository;
import com.example.joes_robot_shop.service.OrderService;
import com.example.joes_robot_shop.service.ProductService;
import com.example.joes_robot_shop.service.ProductServiceImpl;
import com.example.joes_robot_shop.service.UserService;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Before;
import org.hibernate.Hibernate;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
//import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import static com.example.joes_robot_shop.StringDatas.productList;

@Slf4j
@TestMethodOrder(MethodOrderer.OrderAnnotation.class) // gérer l'ordre d'exécution des tests
@SpringBootTest
public class AddToDb {

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private Environment environment;




    @BeforeAll
    public static void beforeAll(){
        System.setProperty("spring.jpa.hibernate.ddl-auto","create");

    }

    @AfterAll
    public static void afterAll(){
        System.setProperty("spring.jpa.hibernate.ddl-auto","update");
    }

    @Test
    @org.junit.jupiter.api.Order(1)
    public void addProduct() throws DatabaseActionException {
        Gson g = new Gson();
        Type listType = new TypeToken<List<ProductModel>>() {}.getType();
        List<ProductModel> productsToAdd = g.fromJson(productList, listType);
//        productsToAdd.forEach(System.out::println);
        List<Product> productsAdded= productService.addProductsBatch(productsToAdd);
        Assertions.assertEquals(productsToAdd.size(),productsAdded.size());
    }



    @Test
    @org.junit.jupiter.api.Order(2)
    public void addUsers() throws DatabaseActionException, EntityAlreadyExistException {
        Gson g = new Gson();
        Type listType = new TypeToken<List<UserModel>>() {}.getType();
        List<UserModel> userToAdd = g.fromJson(StringDatas.usersList, listType);
        userToAdd.forEach(System.out::println);
        List<User> userAdded= userService.addUserBatch(userToAdd);
        Assertions.assertEquals(userToAdd.size(),userAdded.size());
    }

    @Test
    @org.junit.jupiter.api.Order(3)
    public void addCartToUser() throws EntityNotFoundException {
        User userJim = userService.findUserByEmail("jim@joesrobotshop.com").get();
        User userJoe = userService.findUserByEmail("joe@joesrobotshop.com").get();


        Cart cartJim = new Cart();
//        cartJim.setUser(userJim);

        List<Product> products = productService.getAllProduct();

        for (int i = 0; i < 3; i++) {
            cartJim.addProduct(products.get(i),1+i);
        }
        userJim.updateCart(cartJim);
        Cart cartJoe = new Cart();
//        cartJoe.setUser(userJoe);

        for (int i = 3; i < 6; i++) {
            cartJoe.addProduct(products.get(i),1+i);
        }
        userJoe.updateCart(cartJoe);

        User userJimRes = userService.save(userJim);
        User userJoeRes = userService.save(userJoe);

        log.info("userJimRes: "+ userJimRes.getCart().toString());
        log.info("userJoeRes: "+ userJoeRes.getCart());

        Assertions.assertTrue(userJimRes.getCart().getCartProducts().stream().anyMatch(cartProduct -> cartProduct.getProduct().getName().equals(products.getFirst().getName())));
        Assertions.assertTrue(userJoeRes.getCart().getCartProducts().stream().anyMatch(cartProduct -> cartProduct.getProduct().getName().equals(products.get(3).getName())));

    }

    @Test
    @org.junit.jupiter.api.Order(4)
    public void addOrdersToUser() throws EntityNotFoundException {
        User userJim = userService.findUserByEmail("jim@joesrobotshop.com").get();
        User userJoe = userService.findUserByEmail("joe@joesrobotshop.com").get();

        List<Product> products = productService.getAllProduct();

        Order order1Jim = new Order();
        order1Jim.setUser(userJim);
        for (int i = 0; i < 3; i++) {
            order1Jim.addProduct(products.get(i),1+i);
        }
        Order order1JimSaved = orderService.save(order1Jim);
        System.out.println(order1JimSaved.toString());


//        userJim.getOrders().add(order1JimSaved);
//        User userJimRes = userService.save(userJim);

//        Assertions.assertTrue(userJimRes.getOrders().getFirst().getProducts().stream().anyMatch(orderProduct -> orderProduct.getProduct().getName().equals(products.getFirst().getName())));


    }
}
