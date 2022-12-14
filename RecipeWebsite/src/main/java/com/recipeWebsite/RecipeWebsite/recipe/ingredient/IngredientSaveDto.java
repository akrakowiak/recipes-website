package com.recipeWebsite.RecipeWebsite.recipe.ingredient;

import lombok.Data;

@Data
public class IngredientSaveDto {
    private String name;
    private Double amount;
    private String unit;
}
