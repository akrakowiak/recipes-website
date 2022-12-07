package com.recipeWebsite.RecipeWebsite.recipe.search;

import com.recipeWebsite.RecipeWebsite.recipe.cuisine.CuisineService;
import com.recipeWebsite.RecipeWebsite.recipe.diet.DietService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.io.IOException;
import java.util.List;

@ControllerAdvice(assignableTypes = SearchRecipeController.class)
@RequiredArgsConstructor
public class SearchRecipeControllerAdvice {

    private final DietService dietService;
    private final CuisineService cuisineService;

    // error with attempt to connection to the api or retrieve data from there
    @ExceptionHandler({IOException.class, IllegalStateException.class})
    public String handleExceptionsWithApiConnection() {
        return "redirect:/search-recipes/error";
    }

    @ModelAttribute("dietsList")
    public List<String> diets() {
        List<String> diets = dietService.getDiets();
        diets.add(0, "All");
        return diets;
    }

    @ModelAttribute("cuisinesList")
    public List<String> cuisines() {
        return cuisineService.getCuisines();
    }
}
