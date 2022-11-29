package com.recipeWebsite.RecipeWebsite.recipe.save;

import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/recipes/save")
@RequiredArgsConstructor
public class SaveRecipeController {

    private final RecipeService recipeService;


//    @GetMapping
//    public String getSaveRecipeView() {
//        return "save-recipe-view";
//    }
//
//    @PostMapping
//    public String saveRecipe(@ModelAttribute Recipe toSave) {
//        return ""
//    }
}
