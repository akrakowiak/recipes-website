package com.recipeWebsite.RecipeWebsite.recipe.save;

import java.util.Set;

public interface RecipeSaveService {

    void saveRecipe(RecipeSaveDto recipeSaveDto, Long userId);
    void saveInitialData(Set<String> cuisines, Set<String> recipes, Set<String> units, Integer recipesNumber);
}
