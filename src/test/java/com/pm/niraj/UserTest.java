package com.pm.niraj;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserTest {
    @Test
    void testCanCreateUser() {
        User user = new User("Niraj");
        assertEquals("Niraj", user.getName());
    }
}
