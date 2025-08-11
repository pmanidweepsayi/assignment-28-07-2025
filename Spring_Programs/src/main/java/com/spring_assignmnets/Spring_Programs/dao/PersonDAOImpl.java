package com.spring_assignmnets.Spring_Programs.dao;

import com.spring_assignmnets.Spring_Programs.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PersonDAOImpl implements PersonDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Person> getAll() {
        return jdbcTemplate.query("SELECT * FROM person", new PersonRowMapper());
    }

    @Override
    public Person getById(int id) {
        return jdbcTemplate.queryForObject("SELECT * FROM person WHERE id = ?", new PersonRowMapper(), id);
    }

    @Override
    public void create(Person person) {
        jdbcTemplate.update("INSERT INTO person VALUES (?, ?, ?, ?)",
                person.getId(), person.getAge(), person.getFirstName(), person.getLastName());
    }

    @Override
    public void update(Person person) {
        jdbcTemplate.update("UPDATE person SET age = ?, first_name = ?, last_name = ? WHERE id = ?",
                person.getAge(), person.getFirstName(), person.getLastName(), person.getId());
    }

    @Override
    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM person WHERE id = ?", id);
    }
}
