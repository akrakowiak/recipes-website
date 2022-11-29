package com.recipeWebsite.RecipeWebsite.recipe.search;

import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.RecipeService;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.CuisineService;
import com.recipeWebsite.RecipeWebsite.recipe.diet.DietRepository;
import com.recipeWebsite.RecipeWebsite.recipe.diet.DietService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static org.springframework.http.MediaType.*;

@Slf4j
@RequiredArgsConstructor
@RequestMapping("/recipes/search")
@SessionAttributes({"searchingResult"})
@Controller
public class SearchRecipeController {

    private final RecipeService recipeService;
    private final DietService dietService;
    private final CuisineService cuisineService;

    @GetMapping
    public String getSearchRecipesView(
            @ModelAttribute SearchRecipeForm searchRecipeForm, SessionStatus sessionStatus) {
        sessionStatus.setComplete();
        return "search-recipes-view";
    }

    @PostMapping
    public String searchRecipes(
            @Valid @ModelAttribute SearchRecipeForm form,
            BindingResult bindingResult, Model model) throws IOException {

        log.info("Searching recipe by {}", form);
        if (bindingResult.hasErrors()) {
            return "search-recipes-view";
        }

        model.addAttribute("searchingResult", recipeService.getRecipes(form));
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
