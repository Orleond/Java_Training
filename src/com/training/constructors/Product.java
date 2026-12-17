package com.training.constructors;

import java.math.BigDecimal;
import java.util.Objects;

public class Product {
    private String name;
    private BigDecimal price;
    private String category;

    public Product() {
    }

    public Product(String name, BigDecimal price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public Product(Product product) {
        Objects.requireNonNull(product, "Product cannot be null");
        this.name = product.name;
        this.price = product.price;
        this.category = product.category;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getPrice() {
        return price;
    }
}

class ProductTest {
    public static void main(String[] args) {
        Product productOrigin = new Product("Холодильник", new BigDecimal("1200.00"),
                                    "Бытовая техника");
        Product productCopy = new Product(productOrigin);

        productCopy.setPrice(new BigDecimal("1465.00"));

        System.out.println("Оригинальная цена: " + productOrigin.getPrice());
        System.out.println("Цена копии: " + productCopy.getPrice());
    }
}
