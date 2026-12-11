package com.workafella;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class WorkafellaBackendApplication {

    public static void main(
            String[] args
    ) {

        SpringApplication.run(
                WorkafellaBackendApplication.class,
                args
        );
    }
}