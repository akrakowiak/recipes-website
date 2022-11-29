package com.recipeWebsite.RecipeWebsite;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class RecipeWebsiteApplication {

	public static void main(String[] args) {
		SpringApplication.run(RecipeWebsiteApplication.class, args);
	}

}
