package com.spring.simspring.config;

import com.spring.simspring.model.User;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class appConfig {
    @PostConstruct
    public void init(){


    }

    @PreDestroy
    public void destroy(){


    }

    @Bean
    public User user1() {
        System.out.println("User Bean Created");
        return new User();
    }
    @Bean
    public Car car() {
        System.out.println("Car Bean Created");
        return new Car();
    }

}
