package com.spring_assignmnets.Spring_Programs;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp5 {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        Item item = (Item) context.getBean("itemBean");
        item.display();
    }
}

/*
 Item ID: 1
Item Name: Bluetooth Speaker
Price: 2999.99
Category ID: 101
Category Name: Electronics
*/
