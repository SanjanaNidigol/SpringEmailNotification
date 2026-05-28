package com.example.mail;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableAsync; // Enables asynchronous method execution

/**
 * Main Spring Boot application class for JavaMail demo.
 * @EnableAsync: Activates Spring's asynchronous method execution capability.
 */
@SpringBootApplication
@EnableFeignClients(basePackages = "com.example.mail.client")
@EnableAsync // This annotation is crucial for @Async to work
public class SpringMailDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringMailDemoApplication.class, args);
    }
}