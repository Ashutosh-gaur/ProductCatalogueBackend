package com.catalogue.service;




import java.util.List;
import java.util.Optional;

import com.catalogue.entity.Product;

public interface ProductService {
    List<Product> getAllProducts();
   
    Product createProduct(Product product);
   
    void deleteProduct(Long id);
}

