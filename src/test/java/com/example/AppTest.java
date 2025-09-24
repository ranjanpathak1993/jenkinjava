package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {
    @Test
    void testGreetWithName() {
        assertEquals("Hello, Ranjan!", App.greet("Ranjan"));
    }

    @Test
    void testGreetNull() {
        assertEquals("Hello, world!", App.greet(null));
    }
}