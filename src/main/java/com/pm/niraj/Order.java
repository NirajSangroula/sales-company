package com.pm.niraj;

import java.util.Map;

public class Order {
    private User user;
    private final int id;
    private final Map<Product, Integer> products;

    public Order(int id) {
        this.id = id;
        products = new java.util.HashMap<>();
    }

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public int getId() {
        return id;
    }

    public void addProduct(Product product, int quantity) {
        if(product.getPrice() < 0) {
            throw new OrderLoadingException("Product price cannot be negative");
        }
        if(quantity > 0) {
            products.put(product, products.getOrDefault(product, 0) + quantity);
        }
        else if(quantity < 0) {
            throw new OrderLoadingException("Product quantity must be greater than zero");
        }
    }

    public Map<Product, Integer> getProducts() {
        return products;
    }

    public double getTotalPrice() {
        double total = 0.0;
        for(Map.Entry<Product, Integer> entry : products.entrySet()) {
            Product product = entry.getKey();
            Integer quantity = entry.getValue();

            total += product.getPrice() * quantity;
        }
        return total;
    }
}
