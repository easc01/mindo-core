package com.mindolabs.mindo.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableAspectJAutoProxy
@EnableMongoAuditing(auditorAwareRef = "auditorProvider")
public class MindoCoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(MindoCoreApplication.class, args);
	}

}
