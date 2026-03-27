package com.ecom.productcatalog.service;

import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

      private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {

        this.productRepository = productRepository;
    }

    // This method will fetch all the products to display.
    public List<Product> getAllProducts(){

        return productRepository.findAll();
    }

    // After add a filter this method will filter the products based on their categories.
    public List<Product> getAllProductByCategory(Long categoryId){
        return productRepository.findByCategoryId(categoryId);
    }
}
