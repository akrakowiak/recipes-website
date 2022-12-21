package com.recipeWebsite.RecipeWebsite.recipe;

import com.recipeWebsite.RecipeWebsite.recipe.mapper.RecipeMapper;
import com.recipeWebsite.RecipeWebsite.recipe.search.RecipeSearchDto;
import com.recipeWebsite.RecipeWebsite.user.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RequestMapping("/recipes")
@SessionAttributes({"searchingResult"})
@Controller
public class RecipeController {

    private final RecipeService recipeService;

    @GetMapping("/search")
    public String getSearchRecipesView(
            @ModelAttribute RecipeSearchDto searchRecipeForm,
            SessionStatus sessionStatus) {
        sessionStatus.setComplete();
        return "search-recipes";
    }

    @PostMapping("/search")
    public String searchRecipes(
            @Valid @ModelAttribute RecipeSearchDto RecipeSearchDto,
            BindingResult bindingResult, Model model) throws IOException {

        log.info("Searching recipe by {}", RecipeSearchDto);
        if (bindingResult.hasErrors()) {
            return "search-recipes";
        }

        model.addAttribute("searchingResult", recipeService.getRecipes(RecipeSearchDto));
        return "redirect:/recipes/search/result";
    }

    @GetMapping("/search/result/{id}")
    public String recipeDetail(@PathVariable Long id, Model model) {
        RecipeReadDto recipe = recipeService.getRecipeById(id);
        model.addAttribute("recipe", recipe);
        return "recipe-detail";
    }

    @GetMapping("/user")
    public String recipesCreatedByUser(@AuthenticationPrincipal User user, Model model) {
        List<RecipeReadDto> recipes = recipeService.getRecipesCreatedByUser(user.getId());
        model.addAttribute("recipes", recipes);
        return "user-created-recipes";
    }

    @GetMapping("/rate/{recipeId}")
    public String rateRecipeView(@PathVariable("recipeId") Long recipeId) {
        return "rate-recipe";
    }

    @GetMapping("/search/error")
    public String getErrorView() {
        return "search-recipes-error";
    }

    @GetMapping("/search/result")
    public String getResultOfSearchingRecipes(Model model) {
        return "search-recipes-result";
    }

}
