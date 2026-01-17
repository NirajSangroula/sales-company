package com.pm.niraj;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductTest {
    @Test
    void testCanCreateProduct() {
        Product product = new Product("Iphone", 1800.0);
        assertEquals("Iphone", product.getName());
        assertEquals(1800.0, product.getPrice());
    }


}
