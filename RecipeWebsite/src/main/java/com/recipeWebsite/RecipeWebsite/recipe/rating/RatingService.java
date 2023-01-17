package com.recipeWebsite.RecipeWebsite.recipe.rating;

import java.util.List;

public interface RatingService {

    void rateRecipe(Long userId, Long recipeId, RatingAddDto ratingAddDto);

    List<Rating> findRatingsByRecipe(Long recipeId);
}
