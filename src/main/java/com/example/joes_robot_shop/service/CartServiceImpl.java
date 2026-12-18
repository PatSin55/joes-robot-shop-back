package com.example.joes_robot_shop.service;

import com.example.joes_robot_shop.entity.Beans.dataBean.GetCartByUserIdDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.GetUserByIdDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.UpsertCartDataBean;
import com.example.joes_robot_shop.entity.Beans.inBean.*;
import com.example.joes_robot_shop.entity.Cart;
import com.example.joes_robot_shop.entity.CartProduct;
import com.example.joes_robot_shop.entity.Product;
import com.example.joes_robot_shop.entity.User;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import com.example.joes_robot_shop.model.CartModel;
import com.example.joes_robot_shop.model.ProductModel;
import com.example.joes_robot_shop.repository.CartProductRepository;
import com.example.joes_robot_shop.repository.CartRepository;
import com.example.joes_robot_shop.repository.UserRepository;
import com.example.joes_robot_shop.utils.CartUtil;
import com.example.joes_robot_shop.utils.UserUtil;
import com.example.joes_robot_shop.utils.Utils;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CartServiceImpl implements CartService{

    private CartRepository cartRepository;

    private UserService userService;

    private ProductService productService;

    private CartProductRepository cartProductRepository;

    @Override
    public CartModel save(SaveCartInBean saveCartInBean) throws EntityNotFoundException {
        Long userId = Utils.checkExists(saveCartInBean.getUserId(), CartServiceImpl.class,"save", "userId");
//        User user = UserUtil.ch(userId,userRepository);
        User user = Utils.checkEntityExistInDb(userId,userService::getUserById,"userId", CartServiceImpl.class,"save");
        Cart cart = new Cart();
        cart.setUser(user);
//        user.setCart(cart);
        Cart cartSaved =  cartRepository.save(cart);
        return CartUtil.fromCartToCartModel(cartSaved,new ArrayList<>());
    }

    @Override
    public CartModel getUserCart(GetUserCartInBean getUserCartInBean) {
        return null;
    }

    @Override
    @Transactional
    public UpsertCartDataBean upsertCart(UpsetCartInBean upsetCartInBean) throws EntityNotFoundException {
        Utils.checkExists(upsetCartInBean, CartServiceImpl.class,"upsertCart","upsetCartInBean");
        System.out.println(upsetCartInBean);
        Long userId = Utils.checkExists(upsetCartInBean.getUserId(), CartServiceImpl.class,"upsertCart","userId");
        CartModel cartModel = Utils.checkExists(upsetCartInBean.getCartModel(), CartServiceImpl.class,"upsertCart","cartId");
        Long cartId = Utils.checkExists(cartModel.getId(), CartServiceImpl.class,"upsertCart","cartId");
        List<ProductModel> products = Utils.checkExists(cartModel.getProducts(), CartServiceImpl.class,"upsertCart","products");
        User user = Utils.checkEntityExistInDb(userId,userService::getUserById,"userId", CartServiceImpl.class,"save");
        Cart cart = Utils.checkEntityExistInDb(cartId,cartRepository::findById,"userId", CartServiceImpl.class,"save");
        checkUserCart(user, cartId);

        // Recupérer les produits en bd associés au produits renvoyé par le front
        List<Long> productsIds = products.stream().map(ProductModel::getId).toList();
        List<Product> productsInDb = productService.getAllProductsByIds(productsIds);

        //remplissage du nouveau cart
        CartProduct cartProduct;
        List<CartProduct> cartProducts = new ArrayList<>();
        for(ProductModel pm : products){
            cartProduct = new CartProduct();
            cartProduct.setCart(cart);
            cartProduct.setProduct(productsInDb.stream().filter(p-> Objects.equals(p.getId(), pm.getId())).toList().getFirst());
            cartProduct.setQuantity(pm.getQuantity());
            cartProducts.add(cartProduct);
        }
        cart.updateProducts(cartProducts);
        Cart cartSaved = cartRepository.save(cart);

        //Resultat
        CartModel cartModelResponse = CartUtil.fromCartToCartModel(cartSaved,cartProductRepository.getAllProductsInCart(cartSaved.getId()));

        return new UpsertCartDataBean(cartModelResponse);
    }

    @Override
    public GetCartByUserIdDataBean getCartByUserId(GetCartByUserIdInBean getUserByIdInBean) throws EntityNotFoundException {
        Utils.checkExists(getUserByIdInBean, CartServiceImpl.class,"getCartByUserId","getUserByIdInBean");
        Long userId = Utils.checkExists(getUserByIdInBean.getUserId(), CartServiceImpl.class,"getCartByUserId","userId");
        Utils.checkEntityExistInDb(userId,userService::getUserById,"user", CartServiceImpl.class,"getCartByUserId");
        Cart cart = Utils.checkEntityExistInDb(userId,cartRepository::findByUser_Id,"userId", CartServiceImpl.class,"getCartByUserId");

        CartModel cartModelResponse = CartUtil.fromCartToCartModel(cart);

        return new GetCartByUserIdDataBean(cartModelResponse);
    }


    @Override
    public Optional<Cart> getCartById(Long id) {
        return cartRepository.findById(id);
    }

    private void checkUserCart(User user, Long cartId){
        if (user.getCart().getId().equals(cartId)){
            // All good
        }
        else{
            throw new IllegalArgumentException("Le cart ne correspond pas au user. CartId: "+cartId+", adresse: " +
                    user.getEmail());
        }
    }
}
