package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AdminApplication {

    public static void main(String[] args) {

        SpringApplication application = new SpringApplication(AdminApplication.class);
        application.run(args);
        System.err.println("AdminApplication启动成功！");
    }

}
