package com.pm.niraj;

import java.util.List;
import java.util.Set;

public class Company {
    private final String name;
    private final Set<Product> products;
    private List<Order> orders;
    private Set<User> users;

    public Company(String name) {
        this.name = name;
        products = new java.util.HashSet<>();
        orders = new java.util.ArrayList<>();
        users = new java.util.HashSet<>();
    }

    public String getName() {
        return name;
    }

    public Set<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void createOrder(Order order) {
        orders.add(order);
    }

    public List<Order> getOrders() {
        return orders;
    }

    public List<Order> findOrderByUser(String name) {
        List<Order> result = new java.util.ArrayList<>();
        for(Order order : orders) {
            if(order.getUser().getName().equals(name)) {
                result.add(order);
            }
        }
        return result;
    }

    public String getCompanyDetails() {
        StringBuilder result = new StringBuilder();
        result.append(name).append(" company").append("\n")
                .append("Products:\n");
        int i = 1;
        for(Product product : products) {
            result.append(i++).append(". ").append(product.getName())
                  .append(", Price: ").append(product.getPrice()).
                    append("\n");
        }
        return result.toString();
    }

    public void addUser(User user) {
        users.add(user);
    }

    public Set<User> getUsers() {
        return users;
    }

    public User findUser(String user) {
        for(User u : users) {
            if(u.getName().equals(user)) {
                return u;
            }
        }
        return null;
    }
}
