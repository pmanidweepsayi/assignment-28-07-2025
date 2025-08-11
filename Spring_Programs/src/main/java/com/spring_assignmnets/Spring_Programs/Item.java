package com.spring_assignmnets.Spring_Programs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("itemBean") // Now Spring can detect and register this bean
public class Item {
    private int id;
    private String name;
    private double price;
    private Category category;

    @Autowired
    public Item(Category category) {
        this.id = 1;
        this.name = "Bluetooth Speaker";
        this.price = 2999.99;
        this.category = category;
    }

    public void display() {
        System.out.println("Item ID: " + id);
        System.out.println("Item Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Category ID: " + category.getCategoryId());
        System.out.println("Category Name: " + category.getCategoryName());
    }
}
