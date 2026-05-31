package com.insurance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InsuranceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InsuranceApplication.class, args);
        System.out.println("==========================================");
        System.out.println("  Insurance Policy Management System");
        System.out.println("  App running at: http://localhost:8080");
        System.out.println("  H2 Console:     http://localhost:8080/h2-console");
        System.out.println("==========================================");
    }
}