package com.recipeWebsite.RecipeWebsite.recipe.search;

import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeApiService;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeDetail;
import com.recipeWebsite.RecipeWebsite.recipe.api.SearchRecipeResult;
import com.recipeWebsite.RecipeWebsite.recipe.api.config.RecipeApiConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import retrofit2.Call;
import retrofit2.Response;

import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RequestMapping("/search-recipes")
@SessionAttributes({"searchingResult"})
@Controller
public class SearchRecipeController {
    private static final int RECIPES_PER_PAGE = 100;
    private final RecipeApiService recipeApiService;
    private final RecipeApiConfig recipeApiConfig;

    @GetMapping
    public String getSearchRecipesView(
            @ModelAttribute SearchRecipeForm searchRecipeForm, SessionStatus sessionStatus) {
        sessionStatus.setComplete();
        return "search-recipes-view";
    }

    @PostMapping
    public String searchRecipes(
            @Valid @ModelAttribute SearchRecipeForm searchRecipeForm,
            BindingResult bindingResult, Model model) throws IOException {

        log.info("Searching recipe by {}", searchRecipeForm);
        if (bindingResult.hasErrors()) {
            return "search-recipes-view";
        }

        Call<SearchRecipeResult> apiRequest = recipeApiService.searchRecipes(
                searchRecipeForm.getFoodName(),
                searchRecipeForm.getDiet(),
                searchRecipeForm.getExcludedIngredients(),
                searchRecipeForm.getIntolerances(),
                searchRecipeForm.getCuisine(),
                RECIPES_PER_PAGE,
                recipeApiConfig.getKey(),
                recipeApiConfig.getHost());

        Response<SearchRecipeResult> apiResponse = apiRequest.execute();
        if (!apiResponse.isSuccessful()) {
            throw new IllegalStateException("could not connect with recipes api");
        }

        model.addAttribute("searchingResult", apiResponse.body());
        return "redirect:/search-recipes/result";
    }

    @GetMapping("/result/{recipeId}")
    public String getDetailRecipeInformation(@PathVariable long recipeId, Model model) throws IOException {
        Response<RecipeDetail> apiResponse = recipeApiService.getRecipeDetail(
                        recipeId,
                        recipeApiConfig.getKey(),
                        recipeApiConfig.getHost())
                .execute();
        if (!apiResponse.isSuccessful()) {
            throw new IllegalStateException("could not connect with recipes api");
        }
        model.addAttribute("recipeDetail", apiResponse.body());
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

    @ModelAttribute("recipesPerPage")
    public int recipesPerPage() {
        return RECIPES_PER_PAGE;
    }

    @ModelAttribute("dietsList")
    public List<String> diets() {
        return List.of("All","Vegan", "Vegetarian");
    }

    @ModelAttribute("cuisinesList")
    public List<String> cuisines() {
        return List.of(
                "african",
                "chinese",
                "japanese",
                "korean",
                "vietnamese",
                "thai",
                "indian",
                "british",
                "irish",
                "french",
                "italian",
                "mexican",
                "spanish",
                "middle eastern",
                "jewish",
                "american",
                "cajun",
                "southern",
                "greek",
                "german",
                "nordic",
                "eastern european",
                "caribbean",
                "latin american");
    }
}
