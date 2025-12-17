package com.branch.github;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableFeignClients
@ComponentScan({"com.branch.github.configuration", "com.branch.github.business.service"})
public class Application {

	public static void main(final String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
