package com.spring_assignmnets.Spring_Programs;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp3 {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        Freshman freshman = (Freshman) context.getBean("freshman");
        System.out.println("Name: " + freshman.getName());
        System.out.println("Room: " + freshman.getRoom().getLocation());
    }
}

/*
Name: Alice
Room: North Hall #101
*/
