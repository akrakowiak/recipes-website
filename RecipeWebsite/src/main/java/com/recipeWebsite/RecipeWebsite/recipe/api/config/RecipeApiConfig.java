package com.recipeWebsite.RecipeWebsite.recipe.api.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "recipes-api")
public class RecipeApiConfig {
    private String key;
    private String host;
    private String url;
}
