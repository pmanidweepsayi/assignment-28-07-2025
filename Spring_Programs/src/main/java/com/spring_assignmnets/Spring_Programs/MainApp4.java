package com.spring_assignmnets.Spring_Programs;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp4 {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        Account2 acc = (Account2) context.getBean("accountBeanQ4");
        acc.display();
    }
}

/*
 Account Number: 987654321
Account Holder: Mahesh Kumar
Balance: 100000.75
Account Type: Current
*/
