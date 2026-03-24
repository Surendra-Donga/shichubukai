package com.afatlin.shichubukai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ShichubukaiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShichubukaiApplication.class, args);
		ApplicationContext context = SpringApplication.run(ShichubukaiApplication.class, args);
		ResponseGenerator rg = context.getBean(ResponseGenerator.class);
		rg.work();
	}
}
