package com.project.ToEgypt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@EnableJpaRepositories("com.eazybytes.eazyschool.repository")
//@EntityScan("com.eazybytes.eazyschool.model")// Use them only if your entities or repositories are in completely separate packages
public class ToEgyptApplication {

	public static void main(String[] args) {
		SpringApplication.run(ToEgyptApplication.class, args);
	}

}