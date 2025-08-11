package com.spring_assignmnets.Spring_Programs.dao;

import com.spring_assignmnets.Spring_Programs.model.Person;
import java.util.List;

public interface PersonDAO {
    List<Person> getAll();
    Person getById(int id);
    void create(Person person);
    void update(Person person);
    void delete(int id);
}
