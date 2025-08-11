package com.spring_assignmnets.Spring_Programs;

import com.spring_assignmnets.Spring_Programs.config.AppConfig;
import com.spring_assignmnets.Spring_Programs.dao.PersonDAO;
import com.spring_assignmnets.Spring_Programs.model.Person;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp6 {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        PersonDAO personDAO = context.getBean(PersonDAO.class);

        System.out.println("List of person is:");
        personDAO.getAll().forEach(System.out::println);

        System.out.println("\nGet person with ID 2");
        System.out.println(personDAO.getById(2));

        System.out.println("\nCreating person:");
        Person newPerson = new Person(4, 36, "Sergey", "Emets");
        personDAO.create(newPerson);

        System.out.println("\nList of person is:");
        personDAO.getAll().forEach(System.out::println);

        System.out.println("\nDeleting person with ID 2");
        personDAO.delete(2);

        System.out.println("\nUpdating person with ID 4");
        newPerson.setLastName("CHANGED");
        personDAO.update(newPerson);

        System.out.println("\nFinal list of person is:");
        personDAO.getAll().forEach(System.out::println);

        context.close();
    }
}
