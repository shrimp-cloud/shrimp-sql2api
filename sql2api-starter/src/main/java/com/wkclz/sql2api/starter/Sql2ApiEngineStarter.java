package com.wkclz.sql2api.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class Sql2ApiEngineStarter {
    public static void main(String[] args) {
        SpringApplication.run(Sql2ApiEngineStarter.class, args);
    }

}
