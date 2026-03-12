package com.satishlabs.orderstreamservicems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class OrderStreamServiceMsApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderStreamServiceMsApplication.class, args);
    }

}
