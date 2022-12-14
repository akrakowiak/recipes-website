package com.recipeWebsite.RecipeWebsite.recipe.save;

import com.recipeWebsite.RecipeWebsite.recipe.RecipeService;
import com.recipeWebsite.RecipeWebsite.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.validation.Valid;
import java.io.IOException;

@Controller
@RequestMapping("/recipes/save")
@RequiredArgsConstructor
public class SaveRecipeController {

    private final RecipeService recipeService;

    @GetMapping
    public String getSaveRecipeView(@ModelAttribute("recipe") RecipeSaveDto recipeSaveDto) {
        return "save-recipe-view";
    }

    @PostMapping
    public String saveRecipe(
            @AuthenticationPrincipal User currentUser,
            @Valid @ModelAttribute("recipe") RecipeSaveDto recipeSaveDto,
            BindingResult bindingResult) throws IOException {
        if(bindingResult.hasErrors()) {
            return "save-recipe-view";
        }
        recipeService.saveRecipe(recipeSaveDto, currentUser.getId());
        return "redirect:/";
    }

}
