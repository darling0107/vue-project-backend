package com.example;

import com.example.service.MailService;
import jakarta.annotation.Resource;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude= {SecurityAutoConfiguration.class })
//@SpringBootApplication
public class VueProjectBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(VueProjectBackendApplication.class, args);
    }
}