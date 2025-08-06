package com.example.ss6_b2.data;



import com.example.ss6_b2.model.Product;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class Data {
    private final List<Product> products;

    public Data() {
        products = new ArrayList<>();
        products.add(new Product(1, "Iphone 14", 1999.0, "Smartphone cao cấp", "https://example.com/iphone14.jpg"));
        products.add(new Product(2, "Samsung Galaxy S23", 1799.0, "Android flagship", "https://example.com/s23.jpg"));
        products.add(new Product(3, "Macbook Pro", 2999.0, "Laptop mạnh mẽ", "https://example.com/macbook.jpg"));
        products.add(new Product(4, "Dell XPS 13", 1899.0, "Laptop nhỏ gọn", "https://example.com/xps.jpg"));
        products.add(new Product(5, "Sony WH-1000XM5", 399.0, "Tai nghe chống ồn", "https://example.com/sony.jpg"));
        products.add(new Product(6, "Apple Watch", 499.0, "Đồng hồ thông minh", "https://example.com/applewatch.jpg"));
        products.add(new Product(7, "iPad Pro", 1099.0, "Máy tính bảng", "https://example.com/ipad.jpg"));
        products.add(new Product(8, "Canon EOS R5", 3499.0, "Máy ảnh mirrorless", "https://example.com/canon.jpg"));
        products.add(new Product(9, "Kindle Paperwhite", 129.0, "Máy đọc sách", "https://example.com/kindle.jpg"));
        products.add(new Product(10, "PS5", 599.0, "Máy chơi game", "https://example.com/ps5.jpg"));
    }

    public List<Product> getProducts() {
        return products;
    }
}

