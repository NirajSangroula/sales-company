package com.pm.niraj;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {
    Order order;
    User user;

    @BeforeEach
    void setUp() {
        order = new Order(1);
        user = new User("Niraj");
        order.setUser(user);
    }

    @Test
    void testCanCreateOrder() {
        Product product = new Product("Iphone", 1800.0);

        order.addProduct(product, 2);

        assertEquals(1, order.getId());
        assertEquals(user, order.getUser());

        assertOrderContains(product);
        assertProductQuantity(product, 2);
    }

    @Test
    void testOrderWithMultipleProducts() {
        Product product1 = new Product("Laptop", 1200.0);
        Product product2 = new Product("Mouse", 25.0);

        order.addProduct(product1, 1);
        order.addProduct(product2, 3);

        assertOrderContains(product1);
        assertOrderContains(product2);
        assertProductQuantity(product1, 1);
        assertProductQuantity(product2, 3);
    }

    @Test
    void testTotalPriceCalculation() {
        Product product1 = new Product("Tablet", 300.0);
        Product product2 = new Product("Headphones", 150.0);

        order.addProduct(product1, 2); // 2 * 300 = 600
        order.addProduct(product2, 1); // 1 * 150 = 150 = 750 total

        double expectedTotal = 2 * 300.0 + 1 * 150.0;
        assertEquals(expectedTotal, order.getTotalPrice());
    }

    @Test
    void testCannotCreateOrderWith0Quantity(){
        Product product = new Product("Charger", 50.0);
        order.addProduct(product, 0);
        assertDoesNotContain(product);
    }

    @Test
    void testCannotCreateOrderWithNegativeQuantity(){
        Product product = new Product("USB Cable", 15.0);
        assertThrows(OrderLoadingException.class,
                () -> order.addProduct(product, -3));
    }

    @Test
    void testPriceCannotBeNegative() {
        Product product = new Product("Faulty Product", -100.0);
        assertThrows(OrderLoadingException.class,
                () -> order.addProduct(product, 1));
    }

    private void assertDoesNotContain(Product product) {
        assertFalse(order.getProducts().containsKey(product));
    }

    private void assertProductQuantity(Product product, int expected) {
        assertEquals(expected, order.getProducts().get(product));
    }

    private void assertOrderContains(Product product) {
        assertTrue(order.getProducts().containsKey(product));
    }
}
