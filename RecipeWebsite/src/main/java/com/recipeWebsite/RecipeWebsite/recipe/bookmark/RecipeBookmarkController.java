package com.recipeWebsite.RecipeWebsite.recipe.bookmark;

import com.recipeWebsite.RecipeWebsite.mapper.RecipeMapper;
import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.dto.RecipeReadDto;
import com.recipeWebsite.RecipeWebsite.user.User;
import com.recipeWebsite.RecipeWebsite.user.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequestMapping("/recipes")
@RequiredArgsConstructor
public class RecipeBookmarkController {

    private final RecipeMapper recipeMapper;
    private final RecipeBookmarkService recipeBookmarkService;
    private final UserService userService;

    @GetMapping("/bookmarked-by-user")
    public String bookmarkedRecipesView(@AuthenticationPrincipal User currentUser, Model model) {
        User currentUserEntity = (User) userService.loadUserById(currentUser.getId());
        List<Long> bookmarkedRecipesId = recipeBookmarkService.getBookmarkedRecipesId(currentUser.getId());

        List<Recipe> userBookmarkedRecipes = currentUserEntity.getBookmarkedRecipes();
        List<RecipeReadDto> recipesReadDtoList = userBookmarkedRecipes.stream()
                .map(recipeMapper::mapToDto)
                .collect(Collectors.toList());

        model.addAttribute("recipes", recipesReadDtoList);
        model.addAttribute("bookmarkedRecipesId", bookmarkedRecipesId);
        return "user-bookmarked-recipes";
    }

    @PostMapping("/{id}/toggle-bookmark-status")
    public String toggleBookmarkStatus(
            @AuthenticationPrincipal User currentUser, @PathVariable("id") Long recipeId, HttpServletRequest request) {
        recipeBookmarkService.toggleBookmarkStatus(currentUser.getId(), recipeId);
        String refererHeader = request.getHeader("referer");
        if(refererHeader.endsWith("/bookmarked-by-user")) {
            return "redirect:/recipes/bookmarked-by-user";
        }
        return "redirect:/recipes/search/result";
    }
}
