package com.recipeWebsite.RecipeWebsite.recipe.rating;

import com.recipeWebsite.RecipeWebsite.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Controller
@RequiredArgsConstructor
@RequestMapping("/recipes/rate")
public class RecipeRatingController {

    private final RatingService ratingService;

    @GetMapping("/{recipeId}")
    public String rateRecipeView(@PathVariable("recipeId") Long recipeId, Model model) {
        model.addAttribute("recipeId", recipeId);
        model.addAttribute("rating", new RatingAddDto());
        return "rate-recipe";
    }

    @PostMapping("/{recipeId}")
    public String rateRecipe(
            @AuthenticationPrincipal User user,
            @PathVariable("recipeId") Long recipeId,
            @Valid @ModelAttribute("rating") RatingAddDto ratingAddDto,
            BindingResult bindingResult) {
        if(bindingResult.hasErrors()) {
            return "rate-recipe";
        }
        ratingService.rateRecipe(user.getId(), recipeId, ratingAddDto);
        return "redirect:/recipes/search/result/" + recipeId;
    }
}
