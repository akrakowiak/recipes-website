package com.recipeWebsite.RecipeWebsite.recipe.mapper;

import com.recipeWebsite.RecipeWebsite.recipe.ingredient.Ingredient;
import com.recipeWebsite.RecipeWebsite.recipe.ingredient.IngredientReadDto;

public class IngredientMapper {

    public IngredientReadDto mapToDto(Ingredient ingredient) {
        return IngredientReadDto.builder()
                .name(ingredient.getName())
                .unit(ingredient.getUnit().getName())
                .amount(ingredient.getAmount())
                .build();
    }

}
