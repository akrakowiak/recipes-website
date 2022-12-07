package com.recipeWebsite.RecipeWebsite.recipe;

import com.recipeWebsite.RecipeWebsite.recipe.save.RecipeSaveModel;
import com.recipeWebsite.RecipeWebsite.recipe.search.SearchRecipeForm;
import com.recipeWebsite.RecipeWebsite.user.User;

import java.io.IOException;
import java.util.List;
import java.util.Set;

public interface RecipeService {

    List<Recipe> getRecipes(SearchRecipeForm form);

    Recipe getRecipeById(Long id);

    void saveRecipe(RecipeSaveModel saveModel, Long userId) throws IOException;

    void rateRecipe(User user, Recipe recipe);

    void loadInitialData(Set<String> cuisines, Set<String> diets, Set<String> recipes, Integer recipesNumber);

}
