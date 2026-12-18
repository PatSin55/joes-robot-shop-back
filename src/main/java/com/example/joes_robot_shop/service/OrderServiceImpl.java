package com.example.joes_robot_shop.service;

import com.example.joes_robot_shop.entity.*;
import com.example.joes_robot_shop.entity.Beans.dataBean.AddOrderDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.ListOrdersOfUserDataBean;
import com.example.joes_robot_shop.entity.Beans.inBean.AddOrderInBean;
import com.example.joes_robot_shop.entity.Beans.inBean.ListOrdersOfUserInBean;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import com.example.joes_robot_shop.model.CartModel;
import com.example.joes_robot_shop.model.OrderModel;
import com.example.joes_robot_shop.model.ProductModel;
import com.example.joes_robot_shop.repository.OrderRepository;
import com.example.joes_robot_shop.utils.OrderUtil;
import com.example.joes_robot_shop.utils.Utils;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class OrderServiceImpl implements OrderService{

    private OrderRepository orderRepository;

    private UserService userService;

    private ProductService productService;


    @Override
    @Transactional
    public AddOrderDataBean saveOrder(AddOrderInBean addOrderInBean) throws EntityNotFoundException {
        Utils.checkExists(addOrderInBean, OrderServiceImpl.class,"saveOrder","addOrderInBean");
        Long userId = Utils.checkExists(addOrderInBean.getUserId(), OrderServiceImpl.class,"saveOrder","userId");
        OrderModel orderModel = Utils.checkExists(addOrderInBean.getOrderModel(), OrderServiceImpl.class,"saveOrder","orderModel");
        List<ProductModel> products = Utils.checkExists(orderModel.getProducts(), OrderServiceImpl.class,"saveOrder","products");
        User user = Utils.checkEntityExistInDb(userId,userService::getUserById,"userId", OrderServiceImpl.class,"saveOrder");

        // Recupérer les produits en bd associés au produits renvoyé par le front
        List<Long> productsIds = products.stream().map(ProductModel::getId).toList();
        List<Product> productsInDb = productService.getAllProductsByIds(productsIds);

        Order order = new Order();
        OrderProduct orderProduct;
        List<OrderProduct> orderProducts = new ArrayList<>();
        for(ProductModel pm: products){
            orderProduct = new OrderProduct();
            orderProduct.setOrder(order);
            orderProduct.setProduct(productsInDb.stream().filter(p-> Objects.equals(p.getId(), pm.getId())).toList().getFirst());
            orderProduct.setQuantity(pm.getQuantity());
            orderProducts.add(orderProduct);
        }
        order.updateProducts(orderProducts);
        order.setUser(user);
        Order orderSaved = orderRepository.save(order);
        //Link the order and the user
        user.addOrders(orderSaved);
//        Cart cart = user.getCart();
//        cart.clearCartProducts();
//        user.setCart(cart);
        user.getCart().clearCartProducts();
        userService.save(user);

        OrderModel orderModelResponse = OrderUtil.fromOrderToOrderModel(orderSaved);
        return new AddOrderDataBean(orderModelResponse);
    }

    @Override
    public ListOrdersOfUserDataBean listOrders(ListOrdersOfUserInBean listOrdersOfUserInBean) throws EntityNotFoundException {
        Utils.checkExists(listOrdersOfUserInBean, OrderServiceImpl.class,"listOrders","listOrdersOfUserInBean");
        Long userId = Utils.checkExists(listOrdersOfUserInBean.getUserId(), OrderServiceImpl.class,"listOrders","userId");
        User user = Utils.checkEntityExistInDb(userId,userService::getUserById,"userId", OrderServiceImpl.class,"listOrders");

//        List<Order> orders = user.getOrders();
//        List<Order> orderedList = orders.stream().sorted((o1,o2)-> o2.getCreatedAt().compareTo(o1.getCreatedAt())).toList();
        List<Order> orderedList = orderRepository.findAllByUser_IdOrderByCreatedAtDesc(userId);
        List<OrderModel> orderModelResponseList = new ArrayList<>();
        for (Order o : orderedList){
            orderModelResponseList.add(OrderUtil.fromOrderToOrderModel(o));
        }

        return new ListOrdersOfUserDataBean(orderModelResponseList);
    }

    @Override
    public Order save(Order order) {
        return orderRepository.save(order);
    }
}
