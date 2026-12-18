package com.example.joes_robot_shop.service;

import com.example.joes_robot_shop.entity.Beans.dataBean.GetUserByIdDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.LoginDataBean;
import com.example.joes_robot_shop.entity.Beans.dataBean.RegisterDataBean;
import com.example.joes_robot_shop.entity.Beans.inBean.GetUserByIdInBean;
import com.example.joes_robot_shop.entity.Beans.inBean.LoginInBean;
import com.example.joes_robot_shop.entity.Beans.inBean.RegisterInBean;
import com.example.joes_robot_shop.entity.Cart;
import com.example.joes_robot_shop.entity.User;
import com.example.joes_robot_shop.exception.DatabaseActionException;
import com.example.joes_robot_shop.exception.EntityAlreadyExistException;
import com.example.joes_robot_shop.exception.EntityNotFoundException;
import com.example.joes_robot_shop.model.CartModel;
import com.example.joes_robot_shop.model.ProductModel;
import com.example.joes_robot_shop.model.UserModel;
import com.example.joes_robot_shop.repository.UserRepository;
import com.example.joes_robot_shop.utils.UserUtil;
import com.example.joes_robot_shop.utils.Utils;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.example.joes_robot_shop.utils.Utils.sha256;

@Service
@Slf4j
@AllArgsConstructor
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;

    private final CartProductService cartProductService;


    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public User save(User user) {
        return userRepository.save((user));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public Optional<User> findUserByEmail(String email) throws EntityNotFoundException {
        return userRepository.findByEmail(email);


    }

    @Override
    public GetUserByIdDataBean getUserById(GetUserByIdInBean getUserByIdInBean) throws EntityNotFoundException {
        Utils.checkExists(getUserByIdInBean,UserServiceImpl.class,"getUserById","getUserByIdInBean");
        Long userId = Utils.checkExists(getUserByIdInBean.getUserId(),UserServiceImpl.class,"getUserById","getUserByIdInBean");

        User user = getUserById(userId)
                .orElseThrow(() ->
                        EntityNotFoundException.createEntityNotFoundException(
                                userId,
                                "Id",
                                UserServiceImpl.class,
                                "getUserById"
                        )
                );

        return new GetUserByIdDataBean(UserUtil.fromUserToUserModel(user));
    }

    @Override
    public RegisterDataBean register(RegisterInBean registerInBean) throws EntityAlreadyExistException {
        Utils.checkExists(registerInBean,UserServiceImpl.class,"register","registerInBean");
        String firstname = Utils.checkExists(registerInBean.getFirstName(), UserServiceImpl.class,"register","firstname" );
        String lastname = Utils.checkExists(registerInBean.getLastName(), UserServiceImpl.class,"register","lastname" );
        String email = Utils.checkExists(registerInBean.getEmail(), UserServiceImpl.class,"register", "email");
        String password = Utils.checkExists(registerInBean.getPassword(), UserServiceImpl.class,"register","password" );
        List<String> userEmails = userRepository.userEmails();
        // Verification si le user existe
        checkUserAlreadyExist(userEmails,email);
        String hashedPassword = Utils.sha256(password);
        User user = new User(firstname,lastname,email,hashedPassword);
        // Création du cart du user
        Cart cart = new Cart();
        user.updateCart(cart);
        //Sauvegarde
        User userSaved = save(user); // ca save le cart à cause du cascade
        CartModel cartModel = new CartModel();
        cartModel.setId(userSaved.getCart().getId());
        cartModel.setProducts(new ArrayList<>());

        RegisterDataBean registerDataBean = new RegisterDataBean();
        registerDataBean.setUserModel(UserUtil.fromUserToUserModel(userSaved));
        registerDataBean.setCartModel(cartModel);

        //Renvoyer les models?
        return registerDataBean;
    }



    @Override
    public LoginDataBean login(LoginInBean loginInBean) throws EntityNotFoundException {
        Utils.checkExists(loginInBean,UserServiceImpl.class,"login", "email");
        String email = Utils.checkExists(loginInBean.getEmail(), UserServiceImpl.class,"login", "email");
        String password = Utils.checkExists(loginInBean.getPassword(), UserServiceImpl.class,"login", "password");
        User user = findUserByEmail(email)
                .orElseThrow(() ->
                        EntityNotFoundException.createEntityNotFoundException(
                                email,
                                "Email",
                                UserServiceImpl.class,
                                "login"
                        )
                );

       if (matches(password,user.getPassword())){
           //C'est bon
       }
       else {
           log.error("Le mot de passe ne correspond pas au User"+user+", classe: "+this.getClass().getName()+"fonction: login");
           throw new IllegalArgumentException("Le mot de passe ne correspond pas au User"+user+", classe: "+this.getClass().getName()+"fonction: login");
       }
       //Récupération des produits du cart
        List<ProductModel> products = cartProductService.getAllProductsInCart(user.getCart().getId());
        CartModel cart = new CartModel();
        cart.setId(user.getCart().getId());
        cart.setProducts(products);

        // Resultat
       LoginDataBean loginDataBean = new LoginDataBean();
       loginDataBean.setUserModel(UserUtil.fromUserToUserModel(user));
       loginDataBean.setCartModel(cart);
        return loginDataBean;
        
    }

    @Transactional
    @Override
    public List<User> addUserBatch(List<UserModel> usersToAdd) throws EntityAlreadyExistException, DatabaseActionException {
        User user;
        String password;
        List<User> userAdded;
        List<String> userEmails = userRepository.userEmails();
        List<User> users = new ArrayList<>();
        for(UserModel u : usersToAdd){
            user = new User();
            user.setEmail(Utils.checkExists(u.getEmail(), UserServiceImpl.class,"addUserBatch","email" ));
            user.setFirstName(Utils.checkExists(u.getFirstName(), UserServiceImpl.class,"addUserBatch","firstName" ));
            user.setLastName(Utils.checkExists(u.getLastName(), UserServiceImpl.class,"addUserBatch", "lastName"));
            password = Utils.checkExists(u.getPassword(), UserServiceImpl.class,"addUserBatch","password" );
            user.setPassword(Utils.sha256(password));
            checkUserAlreadyExist(userEmails,user.getEmail());
            users.add(user);
        }
        try {
            userAdded = userRepository.saveAll(users);
        }
        catch (Exception e){
            throw DatabaseActionException.createDatabaseActionException(usersToAdd, ProductServiceImpl.class,"addProductsBatch");
        }
        return userAdded;


    }

    private void checkUserAlreadyExist(List<String> userEmails, String emailToCheck) throws EntityAlreadyExistException {
        if(userEmails.stream().anyMatch(u->u.equals(emailToCheck))){
            throw EntityAlreadyExistException.createEntityAlreadyExistException("Utilisateur avec email: "+emailToCheck, UserServiceImpl.class,"register");
        }
        else {
            //C'est bon. Le user existe pas
        }
    }


     private static boolean matches(
            String rawPassword,
            String hashedPassword
    ) {

        String hashOfInput = sha256(rawPassword);

        return hashOfInput.equals(hashedPassword);
    }
}
