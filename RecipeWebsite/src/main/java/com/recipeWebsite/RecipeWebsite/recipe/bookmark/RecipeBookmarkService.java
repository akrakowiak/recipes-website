package com.recipeWebsite.RecipeWebsite.recipe.bookmark;

import java.util.List;

public interface RecipeBookmarkService {
    void toggleBookmarkStatus(Long userId, Long recipeId);

    List<Long> getBookmarkedRecipesId(Long userId);
}
