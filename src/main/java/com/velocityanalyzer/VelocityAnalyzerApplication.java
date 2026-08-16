package com.velocityanalyzer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class VelocityAnalyzerApplication {

    public static void main(String[] args) {
        // This single line boots up the embedded Tomcat server and initializes all dependencies
        SpringApplication.run(VelocityAnalyzerApplication.class, args);
    }

    /**
     * A simple Bean to test that the application context loaded successfully.
     * It runs immediately after the application starts.
     */
    @Bean
    public CommandLineRunner printHelloWorld() {
        return args -> {
            System.out.println("=================================================");
            System.out.println("Hello World! Velocity Analyzer is up and running.");
            System.out.println("=================================================");
        };
    }
}