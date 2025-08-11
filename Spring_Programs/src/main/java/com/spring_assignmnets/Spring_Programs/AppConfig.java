package com.spring_assignmnets.Spring_Programs;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration  // Tells Spring this is a configuration class
@ComponentScan("com.spring_assignmnets.Spring_Programs")  // Scan this package for @Component
@PropertySource("classpath:application.properties")  // Load the .properties file
public class AppConfig {
}
