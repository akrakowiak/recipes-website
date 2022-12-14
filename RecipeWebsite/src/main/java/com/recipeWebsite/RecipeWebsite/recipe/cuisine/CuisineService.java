package com.recipeWebsite.RecipeWebsite.recipe.cuisine;

import java.util.List;

public interface CuisineService {

    List<Cuisine> getCuisines();

    Cuisine getCuisine(String name);

    void saveAll(Iterable<Cuisine> cuisines);

}
