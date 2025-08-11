package com.spring_assignmnets.Spring_Programs.dao;

import com.spring_assignmnets.Spring_Programs.model.Person;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PersonRowMapper implements RowMapper<Person> {
    @Override
    public Person mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Person(
            rs.getInt("id"),
            rs.getInt("age"),
            rs.getString("first_name"),
            rs.getString("last_name")
        );
    }
}
