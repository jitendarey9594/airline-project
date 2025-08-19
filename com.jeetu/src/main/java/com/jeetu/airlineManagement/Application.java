package com.jeetu.airlineManagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.jeetu.airlineManagement.entity")       // Scan JPA entities
@EnableJpaRepositories(basePackages = "com.jeetu.airlineManagement.repository")  // Scan repositories
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}
