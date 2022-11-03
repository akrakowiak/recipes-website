package com.recipeWebsite.RecipeWebsite.recipe.api;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Recipe {
    private long id;
    private int servings;
    private int readyInMinutes;
    private String title;
    private String sourceUrl;
    private String image;
}
