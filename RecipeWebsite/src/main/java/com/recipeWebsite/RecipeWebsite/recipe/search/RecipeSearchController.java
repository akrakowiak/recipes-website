package com.recipeWebsite.RecipeWebsite.recipe.search;

import com.recipeWebsite.RecipeWebsite.mapper.RecipeMapper;
import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.dto.RecipeReadDto;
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
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequestMapping("/recipes")
@SessionAttributes({"searchingResult"})
@RequiredArgsConstructor
public class RecipeSearchController {

    private final RecipeSearchService recipeSearchService;
    private final RecipeMapper recipeMapper;

    @GetMapping("/search")
    public String searchRecipesView(
            @ModelAttribute RecipeSearchDto searchingDto, SessionStatus sessionStatus) {
        sessionStatus.setComplete();
        return "search-recipes";
    }

    @PostMapping("/search")
    public String searchRecipes(@Valid @ModelAttribute RecipeSearchDto recipeSearchingDto,
                                BindingResult bindingResult, Model model) {
        log.info("Searching recipe by {}", recipeSearchingDto);
        if (bindingResult.hasErrors()) {
            return "search-recipes";
        }

        List<Recipe> recipesList = recipeSearchService.getRecipes(recipeSearchingDto);
        List<RecipeReadDto> recipesDtoList = recipesList.stream()
                .map(recipeMapper::mapToDto)
                .collect(Collectors.toList());
        model.addAttribute("searchingResult", recipesDtoList);
        return "redirect:/recipes/search/result";
    }

    @GetMapping("/search/result")
    public String getResultOfSearchingRecipes(Model model) {
        return "search-recipes-result";
    }

    @GetMapping("/search/result/{id}")
    public String recipeDetail(@PathVariable Long id, Model model) {
        Recipe recipe = recipeSearchService.getRecipeById(id);
        RecipeReadDto recipeReadDto = recipeMapper.mapToDto(recipe);
        model.addAttribute("recipe", recipeReadDto);
        return "recipe-detail";
    }

    @GetMapping("/created-by-user")
    public String recipesCreatedByUser(@AuthenticationPrincipal User user, Model model) {
        List<Recipe> recipes = recipeSearchService.getRecipesCreatedByUser(user.getId());
        List<RecipeReadDto> recipesDtoList = recipes.stream()
                .map(recipeMapper::mapToDto)
                .collect(Collectors.toList());
        model.addAttribute("recipes", recipesDtoList);
        return "user-created-recipes";
    }
}
