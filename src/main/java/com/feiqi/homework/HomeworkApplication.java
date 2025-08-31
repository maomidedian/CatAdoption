package com.feiqi.homework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.feiqi")
@EnableJpaRepositories(basePackages = "com.feiqi.repository")
@EntityScan(basePackages = "com.feiqi.entity")
public class HomeworkApplication {

	public static void main(String[] args) {

		SpringApplication.run(HomeworkApplication.class, args);
	}

}