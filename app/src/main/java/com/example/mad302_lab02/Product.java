package com.example.mad302_lab02;

/**
 * Course: MAD302
 * Lab: 02
 * Name: Ishmeet singh
 * Student ID: A00202436
 * Date: TODAY
 * Description: Product model class holding product data.
 */
public class Product {
    String name;
    double price;
    String description;

    /**
     * Constructor
     */
    public Product(String name, double price, String description) {
        this.name = name;
        this.price = price;
        this.description = description;
    }
}