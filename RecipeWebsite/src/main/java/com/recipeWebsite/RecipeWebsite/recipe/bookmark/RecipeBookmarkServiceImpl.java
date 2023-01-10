package com.recipeWebsite.RecipeWebsite.recipe.bookmark;

import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.search.RecipeSearchService;
import com.recipeWebsite.RecipeWebsite.user.User;
import com.recipeWebsite.RecipeWebsite.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecipeBookmarkServiceImpl implements RecipeBookmarkService {

    private final UserService userService;
    private final RecipeSearchService recipeSearchService;

    @Override
    @Transactional
    public void toggleBookmarkStatus(Long userId, Long recipeId) {
        User user = (User) userService.loadUserById(userId);
        List<Recipe> bookmarkedRecipes = user.getBookmarkedRecipes();
        List<Long> bookmarkedRecipesId = bookmarkedRecipes.stream()
                .map(Recipe::getId)
                .collect(Collectors.toList());

        // check whether user has already bookmarked recipe with this id
        if(bookmarkedRecipesId.contains(recipeId)) {
            bookmarkedRecipes.removeIf(recipe -> recipe.getId().equals(recipeId));
        } else {
            Recipe recipeToBookmark = recipeSearchService.getRecipeById(recipeId);
            bookmarkedRecipes.add(recipeToBookmark);
        }
        user.setBookmarkedRecipes(bookmarkedRecipes);
        System.out.println("Hello world!");
    }

    @Override
    public List<Long> getBookmarkedRecipesId(Long userId) {
        User user = (User) userService.loadUserById(userId);
        return user.getBookmarkedRecipes().stream()
                .map(Recipe::getId)
                .collect(Collectors.toList());
    }
}
