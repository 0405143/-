package com.qf.yuelange;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.qf.yuelange.mybatis.mapper")
public class YuelangeApplication {

    public static void main(String[] args) {
        SpringApplication.run(YuelangeApplication.class, args);
    }

}
