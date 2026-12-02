package com.fraud.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableMongoAuditing
public class Fraud {
    
    public static void main(String[] args) {
        SpringApplication.run(Fraud.class, args);
    }
    
}