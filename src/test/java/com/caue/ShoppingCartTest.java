package com.caue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {
    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart();
        System.out.println("Fresh cart created");
    }

    @AfterEach
    void tearDown() {
        cart.clear();
        System.out.println("Cart cleared");
    }

    @Test
    void addItemTest() {
        cart.addItem("test");
        assertEquals("test",
                cart.items.get(0));
    }

    @Test
    void removeItemTest() {
        cart.addItem("test");
        cart.addItem("test2");
        cart.removeItem("test");
        assertFalse(cart.items.contains("test"));
    }

    @Test
    void clearTest() {
        cart.addItem("test");
        cart.addItem("test2");
        cart.addItem("test3");
        cart.clear();
        assertTrue(cart.items.isEmpty());
    }
}