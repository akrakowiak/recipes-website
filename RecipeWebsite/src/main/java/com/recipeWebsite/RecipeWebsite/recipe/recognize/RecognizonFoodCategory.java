package com.recipeWebsite.RecipeWebsite.recipe.recognize;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RecognizonFoodCategory {
    private String name;
    private double probability;
}
