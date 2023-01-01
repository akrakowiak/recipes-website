package com.recipeWebsite.RecipeWebsite.recipe.rating;

import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.search.RecipeSearchService;
import com.recipeWebsite.RecipeWebsite.user.User;
import com.recipeWebsite.RecipeWebsite.user.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService {

    private final UserService userService;
    private final RecipeSearchService recipeSearchingService;
    private final RatingRepository ratingRepository;

    @Override
    @Transactional
    public void rateRecipe(Long userId, Long recipeId, Integer ratingValue) {
        log.info("User is rating recipe (userID = {}, recipeID = {}, ratingValue = {})",
                userId, recipeId, ratingValue);

        Optional<Rating> userRating = ratingRepository.findByUserAndRecipe(userId, recipeId);
        if(userRating.isPresent()) {
            userRating.get().setRatingValue(ratingValue);
            return;
        }

        Recipe recipe = recipeSearchingService.getRecipeById(recipeId);
        User user = (User) userService.loadUserById(userId);

        List<Rating> currentRecipeRatings = recipe.getRatings();
        Rating newRating = Rating.builder()
                .ratingValue(ratingValue)
                .user(user)
                .recipe(recipe)
                .build();

        currentRecipeRatings.add(newRating);
        recipe.setRatings(currentRecipeRatings);
        ratingRepository.save(newRating);
    }
}
