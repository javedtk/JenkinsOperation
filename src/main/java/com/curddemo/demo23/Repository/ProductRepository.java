package com.curddemo.demo23.Repository;

import com.curddemo.demo23.Product.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    //List<Product> saveAll(List<Product> products);

    Product findByName(String name);
}