package com.recipeWebsite.RecipeWebsite.recipe.search;

import com.recipeWebsite.RecipeWebsite.recipe.RecipeController;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.Cuisine;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.CuisineService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice(assignableTypes = RecipeController.class)
@RequiredArgsConstructor
public class SearchRecipeControllerAdvice {

    private final CuisineService cuisineService;

    // error with attempt to connection to the api or retrieve data from there
    @ExceptionHandler({IOException.class, IllegalStateException.class})
    public String handleExceptionsWithApiConnection() {
        return "redirect:/search-recipes/error";
    }

    @ModelAttribute("dietsList")
    public List<String> diets() {
        return List.of("All", "Vegan", "Vegetarian");
    }

    @ModelAttribute("cuisinesList")
    public List<String> cuisines() {
        return cuisineService.getCuisines().stream()
                .map(Cuisine::getName)
                .collect(Collectors.toList());
    }
}
