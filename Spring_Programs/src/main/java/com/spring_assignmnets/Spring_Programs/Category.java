package com.spring_assignmnets.Spring_Programs;

import org.springframework.stereotype.Component;

@Component
public class Category {
    private int categoryId = 101;
    private String categoryName = "Electronics";

    public int getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }
}
