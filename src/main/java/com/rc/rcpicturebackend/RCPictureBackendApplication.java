package com.rc.rcpicturebackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@MapperScan("com.rc.rcpicturebackend.mapper")
@EnableAsync
public class RCPictureBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(RCPictureBackendApplication.class, args);
    }
}
