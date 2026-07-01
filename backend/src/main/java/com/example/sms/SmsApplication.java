package com.example.sms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SmsApplication.java
 * -----------------------------------------------------
 * This is the MAIN entry point of our Spring Boot backend.
 * Running this class starts an embedded web server (Tomcat)
 * on port 8080 and boots up the whole application.
 *
 * @SpringBootApplication is a shortcut that combines:
 *   - @Configuration      (this class can define beans)
 *   - @EnableAutoConfiguration (Spring Boot auto-configures things for us)
 *   - @ComponentScan      (Spring scans this package + sub-packages
 *                          for @Controller, @Service, @Repository, etc.)
 * -----------------------------------------------------
 */
@SpringBootApplication
public class SmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmsApplication.class, args);
        System.out.println("=========================================");
        System.out.println(" Student Management System backend started!");
        System.out.println(" API base URL: http://localhost:8080");
        System.out.println(" H2 Console:   http://localhost:8080/h2-console");
        System.out.println("=========================================");
    }
}
