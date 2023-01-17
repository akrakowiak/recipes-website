package com.recipeWebsite.RecipeWebsite.recipe.search;

import com.recipeWebsite.RecipeWebsite.mapper.RecipeMapper;
import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.bookmark.RecipeBookmarkService;
import com.recipeWebsite.RecipeWebsite.recipe.dto.RecipeReadDto;
import com.recipeWebsite.RecipeWebsite.recipe.rating.Rating;
import com.recipeWebsite.RecipeWebsite.recipe.rating.RatingService;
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
@SessionAttributes({"searchingResult", "bookmarkedRecipesId"})
@RequiredArgsConstructor
public class RecipeSearchController {

    private final RecipeSearchService recipeSearchService;
    private final RecipeBookmarkService recipeBookmarkService;
    private final RatingService ratingService;
    private final RecipeMapper recipeMapper;

    @GetMapping("/search")
    public String searchRecipesView(
            @ModelAttribute RecipeSearchDto searchingDto, SessionStatus sessionStatus) {
        sessionStatus.setComplete();
        return "search-recipes";
    }

    @PostMapping("/search")
    public String searchRecipes(@AuthenticationPrincipal User currentUser,
                                @Valid @ModelAttribute RecipeSearchDto recipeSearchingDto,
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
    public String getResultOfSearchingRecipes(@AuthenticationPrincipal User currentUser, Model model) {
        List<Long> bookmarkedRecipesId = List.of();
        if(currentUser != null) {
            bookmarkedRecipesId = recipeBookmarkService.getBookmarkedRecipesId(currentUser.getId());
        }
        model.addAttribute("bookmarkedRecipesId", bookmarkedRecipesId);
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

    @GetMapping("/search/result/{id}/ratings")
    public String recipeRatingsList(@PathVariable("id") Long recipeId, Model model) {
        List<Rating> ratings = ratingService.findRatingsByRecipe(recipeId);
        model.addAttribute("ratings", ratings);
        model.addAttribute("recipeId", recipeId);
        return "ratings-list";
    }
}
