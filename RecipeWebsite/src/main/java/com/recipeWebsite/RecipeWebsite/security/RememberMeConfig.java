package com.recipeWebsite.RecipeWebsite.security;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "remember-me")
public class RememberMeConfig {
    private String key;
    private int tokenValidity; // token time validity is set up in seconds
}
