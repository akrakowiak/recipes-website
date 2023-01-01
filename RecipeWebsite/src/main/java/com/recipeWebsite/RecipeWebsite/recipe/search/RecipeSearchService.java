package com.recipeWebsite.RecipeWebsite.recipe.search;

import com.recipeWebsite.RecipeWebsite.recipe.Recipe;

import java.util.List;

public interface RecipeSearchService {

    List<Recipe> getRecipes(RecipeSearchDto searchingDto);

    List<Recipe> getRecipesCreatedByUser(Long userId);

    Recipe getRecipeById(Long id);
}
