package com.recipeWebsite.RecipeWebsite.recipe.delete;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequestMapping("/recipes/{id}/delete")
@RequiredArgsConstructor
public class RecipeDeleteController {

    private final RecipeDeleteService recipeDeleteService;

    @PostMapping
    public String deleteRecipe(@PathVariable("id") Long recipeId) {
        recipeDeleteService.deleteRecipe(recipeId);
        return "redirect:/recipes/created-by-user";
    }
}
