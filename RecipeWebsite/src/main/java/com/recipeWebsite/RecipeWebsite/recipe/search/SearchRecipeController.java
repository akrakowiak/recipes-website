package com.recipeWebsite.RecipeWebsite.recipe.search;

import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.RecipeService;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.CuisineService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import javax.validation.Valid;
import java.io.IOException;

@Slf4j
@RequiredArgsConstructor
@RequestMapping("/recipes/search")
@SessionAttributes({"searchingResult"})
@Controller
public class SearchRecipeController {

    private final RecipeService recipeService;
    private final CuisineService cuisineService;

    @GetMapping
    public String getSearchRecipesView(
            @ModelAttribute RecipeSearchDto searchRecipeForm, SessionStatus sessionStatus) {
        sessionStatus.setComplete();
        return "search-recipes-view";
    }

    @PostMapping
    public String searchRecipes(
            @Valid @ModelAttribute RecipeSearchDto RecipeSearchDto,
            BindingResult bindingResult, Model model) throws IOException {

        log.info("Searching recipe by {}", RecipeSearchDto);
        if (bindingResult.hasErrors()) {
            return "search-recipes-view";
        }

        model.addAttribute("searchingResult", recipeService.getRecipes(RecipeSearchDto));
        return "redirect:/recipes/search/result";
    }

    @GetMapping("/result/{id}")
    public String getDetailRecipeInformation(@PathVariable long id, Model model) {
        Recipe recipe = recipeService.getRecipeById(id);
        if(recipe == null) {
            throw new NullPointerException("There is no recipe with this api");
        }
        model.addAttribute("recipe", recipe);
        return "recipe-detail-view";
    }

    @GetMapping("/error")
    public String getErrorView() {
        return "search-recipes-error-view";
    }

    @GetMapping("/result")
    public String getResultOfSearchingRecipes(Model model) {
        return "search-recipes-result-view";
    }

}
