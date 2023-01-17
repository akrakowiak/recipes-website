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
    public void rateRecipe(Long userId, Long recipeId, RatingAddDto ratingDto) {
        Optional<Rating> userRating = ratingRepository.findByUserAndRecipe(userId, recipeId);

        /*
            check whether user has already rated this recipe
            if did then just update previous value
            otherwise add a new rating into the database
        */
        if(userRating.isPresent()) {
            userRating.get().setRatingValue(ratingDto.getRatingValue());
            userRating.get().setDescription(ratingDto.getDescription());
            return;
        }

        Recipe recipe = recipeSearchingService.getRecipeById(recipeId);
        User user = (User) userService.loadUserById(userId);

        List<Rating> currentRecipeRatings = recipe.getRatings();
        Rating newRating = Rating.builder()
                .ratingValue(ratingDto.getRatingValue())
                .description(ratingDto.getDescription())
                .user(user)
                .recipe(recipe)
                .build();

        currentRecipeRatings.add(newRating);
        recipe.setRatings(currentRecipeRatings);
        ratingRepository.save(newRating);
    }

    @Override
    public List<Rating> findRatingsByRecipe(Long recipeId) {
        return ratingRepository.findByRecipe(recipeId);
    }
}
