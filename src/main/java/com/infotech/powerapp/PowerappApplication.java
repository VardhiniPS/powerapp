package com.infotech.powerapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class PowerappApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(PowerappApplication.class, args);
	}

    @Override
    protected SpringApplicationBuilder configure(
            SpringApplicationBuilder application) {

        return application.sources(PowerappApplication.class);
    }

}
