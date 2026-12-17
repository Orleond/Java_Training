package com.shop;

import com.shop.model.Category;
import com.shop.model.Product;
import com.shop.service.ProductService;
import static com.shop.service.ProductService.printInfo;

public class Main {
    public static void main(String[] args) {
        Product product = new Product();
        Category category = new Category();
        ProductService productService = new ProductService();
        printInfo();
    }
}
