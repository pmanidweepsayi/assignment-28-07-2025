package com.spring_assignmnets.Spring_Programs.config;

import org.springframework.context.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
@ComponentScan(basePackages = "com.spring_assignmnets.Spring_Programs")
public class AppConfig {

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setUrl("jdbc:mysql://localhost:3306/springdb");
        ds.setUsername("root");
        ds.setPassword("1234");
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        return ds;
    }

    @Bean
    public JdbcTemplate jdbcTemplate() {
        return new JdbcTemplate(dataSource());
    }
}
/*
 List of person is:
Person{id=1, age=21, firstName='Vlad', lastName='Boyarskiy'}
Person{id=2, age=30, firstName='Oksi', lastName='Bahatskaya'}
Person{id=3, age=32, firstName='Vadim', lastName='Vadimich'}

Get person with ID 2
Person{id=2, age=30, firstName='Oksi', lastName='Bahatskaya'}

Creating person:

List of person is:
Person{id=1, age=21, firstName='Vlad', lastName='Boyarskiy'}
Person{id=2, age=30, firstName='Oksi', lastName='Bahatskaya'}
Person{id=3, age=32, firstName='Vadim', lastName='Vadimich'}
Person{id=4, age=36, firstName='Sergey', lastName='Emets'}

Deleting person with ID 2

Updating person with ID 4

Final list of person is:
Person{id=1, age=21, firstName='Vlad', lastName='Boyarskiy'}
Person{id=3, age=32, firstName='Vadim', lastName='Vadimich'}
Person{id=4, age=36, firstName='Sergey', lastName='CHANGED'}
*/
