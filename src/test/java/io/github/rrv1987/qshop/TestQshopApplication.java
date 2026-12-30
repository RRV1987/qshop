package io.github.rrv1987.qshop;

import org.springframework.boot.SpringApplication;

public class TestQshopApplication {

    public static void main(String[] args) {
        SpringApplication.from(QshopApplication::main)
                .with(TestcontainersConfiguration.class)
                .run(args);
    }
}
