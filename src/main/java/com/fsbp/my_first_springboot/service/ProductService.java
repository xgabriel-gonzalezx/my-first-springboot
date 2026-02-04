package com.fsbp.my_first_springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fsbp.my_first_springboot.exception.ResourceNotFoundException;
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

    public Product searchById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with ID: " + id);
        }
        productRepository.deleteById(id);
    }
}
