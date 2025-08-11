package com.spring_assignmnets.Spring_Programs;



import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp2 {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        Account acc = (Account) context.getBean("accountBean");
        acc.displayDetails();
    }
}

/*
Account Details:
Account Number: 12345
Account Holder: Mahesh
Balance: 8000.5
Bank Details: Bank ID: 101, Bank Name: SBI
*/