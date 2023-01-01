package com.recipeWebsite.RecipeWebsite.recipe.rating;

import com.recipeWebsite.RecipeWebsite.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/recipes/rate")
public class RecipeRatingController {

    private final RatingService ratingService;

    @GetMapping("/{recipeId}")
    public String rateRecipeView(@PathVariable("recipeId") Long recipeId, Model model) {
        model.addAttribute("recipeId", recipeId);
        return "rate-recipe";
    }

    @PostMapping("/{recipeId}")
    public String rateRecipe(
            @AuthenticationPrincipal User user, @PathVariable("recipeId") Long recipeId, Integer ratingValue) {
        ratingService.rateRecipe(user.getId(), recipeId, ratingValue);
        return "redirect:/recipes/search/result/" + recipeId;
    }
}
