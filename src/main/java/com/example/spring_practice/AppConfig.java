package com.example.spring_practice;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

//    @Bean
//    public User user(){
//        return new User("Anurag", 21, address());
//    }

    @Bean
    public Address address(){
        return new Address("CHD", 12100);
    }


}




