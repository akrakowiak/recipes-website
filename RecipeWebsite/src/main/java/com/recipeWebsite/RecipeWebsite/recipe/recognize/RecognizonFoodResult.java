package com.recipeWebsite.RecipeWebsite.recipe.recognize;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecognizonFoodResult {
    private String status;
    private RecognizeFoodController category;
    private Set<RecognizonFoodRecipe> recipes;
}
