package com.fsbp.my_first_springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fsbp.my_first_springboot.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
}
