package com.jieyan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class TliasWebManagemenApplication {

    public static void main(String[] args) {
        SpringApplication.run(TliasWebManagemenApplication.class, args);
    }

}
