package com.openplan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class CommonApplication {
    public static void main(String[] args) {
        System.out.println("###### CommonApplication Module START!!!!!!!!!!!!!! ######");
        System.out.println("###### CommonApplication Module START!!!!!!!!!!!!!! ######");
        System.out.println("###### CommonApplication Module START!!!!!!!!!!!!!! ######");
        SpringApplication.run(CommonApplication.class, args);
    }
}
