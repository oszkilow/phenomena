package com.tipic.phenomena;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.tipic.phenomena"})
public class PhenomenaApplication {

    public static void main(String[] args) {
        SpringApplication.run(PhenomenaApplication.class, args);
    }

}

