package com.fsbp.my_first_springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fsbp.my_first_springboot.model.Product;
import com.fsbp.my_first_springboot.repository.ProductRepository;

@Service
public class ProductService {
    
    private final ProductRepository productRepository; 

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> listProducts() {
        return productRepository.findAll();
    }
}
