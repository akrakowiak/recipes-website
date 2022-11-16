package com.recipeWebsite.RecipeWebsite.recipe.search;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.io.IOException;

@ControllerAdvice(assignableTypes = SearchRecipeController.class)
public class SearchRecipeControllerAdvice {

    // error with attempt to connection to the api or retrieve data from there
    @ExceptionHandler({IOException.class, IllegalStateException.class})
    public String handleExceptionsWithApiConnection() {
        return "redirect:/search-recipes/error";
    }
}
