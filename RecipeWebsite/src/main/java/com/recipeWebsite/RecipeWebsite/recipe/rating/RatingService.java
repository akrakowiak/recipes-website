package com.recipeWebsite.RecipeWebsite.recipe.rating;

public interface RatingService {

    void rateRecipe(Long userId, Long recipeId, Integer ratingValue);
}
