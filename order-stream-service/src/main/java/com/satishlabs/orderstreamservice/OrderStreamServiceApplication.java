package com.satishlabs.orderstreamservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class OrderStreamServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderStreamServiceApplication.class, args);
    }

}
