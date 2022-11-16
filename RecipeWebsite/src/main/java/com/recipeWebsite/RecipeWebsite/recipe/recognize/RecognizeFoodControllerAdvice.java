package com.recipeWebsite.RecipeWebsite.recipe.recognize;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.io.IOException;

@ControllerAdvice(assignableTypes = RecognizeFoodController.class)
public class RecognizeFoodControllerAdvice {

    // error with attempt to connection to the api or retrieve data from there
    @ExceptionHandler({IOException.class, IllegalStateException.class})
    public String handleExceptionsWithApiConnection() {
        return "redirect:/recognize-food/error";
    }
}
