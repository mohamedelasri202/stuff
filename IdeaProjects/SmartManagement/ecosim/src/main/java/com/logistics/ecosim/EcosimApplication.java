package com.logistics.ecosim;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class })
public class EcosimApplication {
    public static void main(String[] args) {
        SpringApplication.run(EcosimApplication.class, args);
    }
}