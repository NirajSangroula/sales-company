package com.pm.niraj;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CompanyTest {
    Company company;
    Product product;
    User user;
    @BeforeEach
    void setUp() {
        company = new Company("TechCorp");
        product = new Product("Smartwatch", 250.0);
        user = new User("Bob");
        company.addProduct(product);
        company.addUser(user);
    }

    @Test
    void testCanCreateCompany(){
        assertEquals("TechCorp", company.getName());
    }

    @Test
    void testCanAddProductToCompany(){
        assertContainsProduct(product);
    }


    @Test
    void testCanAddUsers(){
        assertTrue(company.getUsers().contains(user));
    }

    @Test
    void testCanSearchUserByName() {
        assertEquals(user, company.findUser("Bob"));
    }

    @Test
    void testFindUser_ReturnsNullIfNotFound() {
        assertNull(company.findUser("Bobby"));
    }
    @Nested
    class CreatedOrder{
        Order order;
        Product product;
        Product product1;
        User user;
        @BeforeEach
        void setUp(){
            product = new Product("Camera", 500.0);
            product1 = new Product("Smartwatch", 250.0);
            company.addProduct(product);
            company.addProduct(product1);

            order = new Order(101);
            user = new User("Alice");
            order.setUser(user);

            order.addProduct(product1, 3);
            order.addProduct(product, 5);

            company.createOrder(order);
        }
        @Test
        void testCanMakeOrderOfCompanyProducts(){
            assertTrue(company.getOrders().contains(order));
        }

        // Test cannot create order without product

        // Test to get product by product name - Or product ID

        @Test
        void testSearchOrdersByUserName(){
            assertEquals(order, company.findOrderByUser("Alice").get(0));

        }

        @Test
        void testSearchOrdersByUserName_ReturnsAllOrders(){
            Order anotherOrder = new Order(102);
            anotherOrder.setUser(user);
            anotherOrder.addProduct(product,2);
            company.createOrder(anotherOrder);

            assertEquals(2, company.findOrderByUser("Alice").size());
            assertTrue(company.findOrderByUser("Alice").contains(anotherOrder));
            assertTrue(company.findOrderByUser("Alice").contains(order));
        }
    }

    @Test
    void testShowCompanyDetails(){
        assertEquals("""
                TechCorp company
                Products:
                1. Smartwatch, Price: 250.0
                """, company.getCompanyDetails());
    }
    private void assertContainsProduct(Product product) {
        assertTrue(company.getProducts().contains(product));
    }

}
