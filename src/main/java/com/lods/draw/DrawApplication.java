package com.lods.draw;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DrawApplication {

    static void main(String[] args) {
        SpringApplication.run(DrawApplication.class, args);
        System.out.println("\n========================= Draw Init Done =========================\n");
    }

}
