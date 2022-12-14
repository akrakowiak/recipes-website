package com.recipeWebsite.RecipeWebsite.recipe.save;

import com.recipeWebsite.RecipeWebsite.recipe.cuisine.Cuisine;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.CuisineService;
import com.recipeWebsite.RecipeWebsite.recipe.unit.Unit;
import com.recipeWebsite.RecipeWebsite.recipe.unit.UnitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

import static java.util.stream.Collectors.toList;

@ControllerAdvice(assignableTypes = SaveRecipeController.class)
@RequiredArgsConstructor
public class SaveRecipeControllerAdvice {

    private final CuisineService cuisineService;
    private final UnitService unitService;

    @ModelAttribute("dietsList")
    public List<String> diets() {
        return List.of("All", "Vegan", "Vegetarian");
    }

    @ModelAttribute("cuisinesList")
    public List<String> cuisines() {
        return cuisineService.getCuisines().stream()
                .map(Cuisine::getName)
                .collect(toList());
    }

    @ModelAttribute("unitsList")
    public List<String> units() {
        return unitService.getUnits().stream()
                .map(Unit::getName)
                .collect(toList());
    }

}
