package com.example.ss6_b2.repo;


import com.example.ss6_b2.data.Data;
import com.example.ss6_b2.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepository {
    @Autowired
    private Data data;

    public List<Product> getAllProducts() {
        return data.getProducts();
    }
}

