package com.spring_assignmnets.Spring_Programs;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        // Start Spring context using the AppConfig class
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // Get the bean from Spring container
        DatabaseConfig config = context.getBean(DatabaseConfig.class);

        // Print values from the properties file
        config.printDetails();

        // Close the context
        context.close();
    }
}

/*
Driver: com.mysql.cj.jdbc.Driver
URL: jdbc:mysql://localhost:3306/mydb
Username: root
Password: 1234
*/