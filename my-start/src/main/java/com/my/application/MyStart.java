package com.my.application;

@SpringBootApplication
public class MyStart {

    public static void main(String[] args) {
        SpringApplicationBuilder runBuilder = new SpringApplicationBuilder();
        runBuilder.sources(MyStart.class).run(args);
    }
}
