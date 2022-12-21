package com.recipeWebsite.RecipeWebsite.recipe;

import com.recipeWebsite.RecipeWebsite.recipe.save.RecipeSaveDto;
import com.recipeWebsite.RecipeWebsite.recipe.search.RecipeSearchDto;
import com.recipeWebsite.RecipeWebsite.user.User;

import java.io.IOException;
import java.util.List;
import java.util.Set;

public interface RecipeService {

    List<Recipe> getRecipes(RecipeSearchDto form);

    RecipeReadDto getRecipeById(Long id);

    void saveRecipe(RecipeSaveDto saveModel, Long userId) throws IOException;

    void rateRecipe(User user, Long recipeId);

    List<RecipeReadDto> getRecipesCreatedByUser(Long userId);

    void loadInitialData(Set<String> cuisines, Set<String> recipes, Set<String> units, Integer recipesNumber);

}
