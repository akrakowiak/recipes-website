package com.recipeWebsite.RecipeWebsite.recipe;

import com.recipeWebsite.RecipeWebsite.recipe.search.SearchRecipeForm;
import com.recipeWebsite.RecipeWebsite.user.User;

import java.util.List;
import java.util.Set;

public interface RecipeService {

    List<Recipe> getRecipes(SearchRecipeForm form);

    Recipe getRecipeById(Long id);

    void saveRecipe(Recipe recipe);

    void rateRecipe(User user, Recipe recipe);

    void loadInitialData(Set<String> cuisines, Set<String> diets, Set<String> recipes, Integer recipesNumber);

}
