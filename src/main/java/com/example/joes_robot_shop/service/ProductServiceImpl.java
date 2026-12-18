package com.example.joes_robot_shop.service;

import com.example.joes_robot_shop.entity.Beans.dataBean.ListProductDataBean;
import com.example.joes_robot_shop.entity.CategoryEnum;
import com.example.joes_robot_shop.entity.Product;
import com.example.joes_robot_shop.exception.DatabaseActionException;
import com.example.joes_robot_shop.model.ProductModel;
import com.example.joes_robot_shop.model.ProductNameCat;
import com.example.joes_robot_shop.repository.ProductRepository;
import com.example.joes_robot_shop.utils.ProductUtil;
import com.example.joes_robot_shop.utils.Utils;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getAllProduct() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> getProjectById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public ListProductDataBean getProductList() {
        List<Product> products = getAllProduct();
        List<ProductModel> productModels = new ArrayList<>();
        for(Product p: products){
            productModels.add(ProductUtil.fromProductToProductModel(p));
        }
        ListProductDataBean listProductDataBean = new ListProductDataBean();
        listProductDataBean.setProducts(productModels);
        return listProductDataBean;
    }

    @Override
    @Transactional
    public List<Product> addProductsBatch(List<ProductModel> productsToAdd) throws DatabaseActionException {
        Product product;
        List<Product> productAdded = new ArrayList<>();
        List<ProductNameCat> databaseProducts = productRepository.findAllNameAndCategory();
        System.out.println("databaseProducts: "+ databaseProducts);
        CategoryEnum categoryEnum;
        for (ProductModel p: productsToAdd){
            product = new Product();
            product.setName(Utils.checkExists(p.getName(), ProductServiceImpl.class,"addAllProduct", "name"));
            product.setDescription(Utils.checkExists(p.getDescription(), ProductServiceImpl.class,"addAllProduct","description" ));
            categoryEnum = ProductUtil.getCategoryFromString(Utils.checkExists(p.getCategory(), ProductServiceImpl.class,"addAllProduct","category" ));
            product.setCategory(categoryEnum);
            product.setImageName(Utils.checkExists(p.getImageName(), ProductServiceImpl.class,"addAllProduct","imageName" ));
            product.setPrice(Utils.checkExists(p.getPrice(), ProductServiceImpl.class,"addAllProduct", "price"));
            product.setDiscount(Utils.checkExists(p.getDiscount(), ProductServiceImpl.class,"addAllProduct", "discount"));
            if (!alreadyExist(product,databaseProducts)){
                try {
                    productAdded.add(saveProduct(product));
                }
                catch (Exception e){
                    throw DatabaseActionException.createDatabaseActionException(productsToAdd, ProductServiceImpl.class,"addProductsBatch");
                }

            }
            else {
                // Le produit existe donc ca passe juste son ajout
            }

        }
        return productAdded;
    }

    @Override
    public List<Product> getAllProductsByIds(List<Long> productsIds) {
        return productRepository.findAllByIdIn(productsIds);
    }

    private boolean alreadyExist(Product productToAdd , List<ProductNameCat> products){
        return products.stream().anyMatch(p->p.getName().equals(productToAdd.getName()) && p.getCategory().equals(productToAdd.getCategory()));
    }
}
