package com.training.method_overloading;

public class ProductFormatter {

    public String format(String name) {
        return name;
    }

    public String format(String name, double price) {
        return format(name) + " - " + format(price);
    }

    public String format(String name, double price, String currency) {
        return format(name, price) + " " + currency;
    }

    public double format(double price) {
        return price;
    }

}
