package com.estudo.livetest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Junta 3 anotações: @Configuration + @EnableAutoConfiguration + @ComponentScan.
@SpringBootApplication
public class LivetestApplication {

    public static void main(String[] args) {
        SpringApplication.run(LivetestApplication.class, args);
    }
}
