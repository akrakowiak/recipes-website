package com.recipeWebsite.RecipeWebsite.recipe.save;

import com.recipeWebsite.RecipeWebsite.recipe.cuisine.CuisineService;
import com.recipeWebsite.RecipeWebsite.recipe.diet.DietService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@ControllerAdvice(assignableTypes = SaveRecipeController.class)
@RequiredArgsConstructor
public class SaveRecipeControllerAdvice {

    private final DietService dietService;
    private final CuisineService cuisineService;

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
