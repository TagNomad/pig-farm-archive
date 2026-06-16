package com.example.pigfarm;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.pigfarm.mapper")
public class PigFarmApplication {
    public static void main(String[] args) {
        SpringApplication.run(PigFarmApplication.class, args);
    }
}
