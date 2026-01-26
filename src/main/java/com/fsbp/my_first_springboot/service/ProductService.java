package com.fsbp.my_first_springboot.service;

import java.util.List;
import java.util.Optional;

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

    public Optional<Product> searchById(Long id) {
        return productRepository.findById(id);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
