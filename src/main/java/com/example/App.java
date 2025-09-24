package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello from Jenkins-Git-Maven sample project!");
    }

    public static String greet(String name) {
        if (name == null || name.isBlank()) return "Hello, world!";
        return "Hello, " + name + "!";
    }
}