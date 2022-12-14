package com.recipeWebsite.RecipeWebsite.recipe.ingredient;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class IngredientReadDto {
    private Long id;
    private String name;
    private Double amount;
    private String unit;
}
