package com.recipeWebsite.RecipeWebsite.recipe.api;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ingredient {
    private String name;
    private double amount;
    private String unit;
}
