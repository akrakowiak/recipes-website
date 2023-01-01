package com.recipeWebsite.RecipeWebsite.recipe.search;

import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.RecipeRepository;
import com.recipeWebsite.RecipeWebsite.recipe.dto.RecipeReadDto;
import com.recipeWebsite.RecipeWebsite.mapper.RecipeMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

import static java.lang.String.format;
import static java.util.stream.Collectors.toList;

@Slf4j
@Service
@RequiredArgsConstructor
public class RecipeSearchServiceImpl implements RecipeSearchService {

    private final RecipeRepository recipeRepository;
    private final RecipeMapper recipeMapper;

    @Override
    public List<Recipe> getRecipes(RecipeSearchDto searchingDto) {
        return recipeRepository.findAll().stream()
                .filter(filterByFoodName(searchingDto.getFoodName()))
                .filter(filterByDiet(searchingDto.getDiet()))
                .filter(filterByTime(searchingDto.getTimeToPrepare()))
                .filter(filterByCuisine(searchingDto.getCuisine()))
                .filter(filterByIngredients(searchingDto.getExcludedIngredients()))
                .collect(toList());
    }

    @Override
    public List<Recipe> getRecipesCreatedByUser(Long userId) {
        log.info("Get recipes created by user: userId {}", userId);
        return recipeRepository.findRecipesCreatedByUser(userId);
    }

    private Predicate<Recipe> filterByFoodName(String foodName) {
        if(foodName == null || foodName.isBlank()) {
            return recipe -> true;
        }
        return recipe -> recipe
                .getFoodName()
                .toLowerCase()
                .contains(foodName.toLowerCase());
    }

    private Predicate<Recipe> filterByDiet(String diet) {
        if(diet.equalsIgnoreCase("all")) {
            return recipe -> true;
        }
        return recipe -> {
            if(diet.equalsIgnoreCase("vegan")) {
                return recipe.isVegan();
            }
            return recipe.isVegetarian();
        };
    }

    private Predicate<Recipe> filterByTime(Integer timeToPrepare) {
        if(timeToPrepare == null || timeToPrepare <= 0) {
            return recipe -> true;
        }
        return recipe -> recipe.getTimeToPrepare() >= timeToPrepare;
    }

    private Predicate<Recipe> filterByCuisine(String cuisine) {
        if(cuisine == null || cuisine.isBlank() || cuisine.equals("-")) {
            return recipe -> true;
        }
        return recipe -> {
            if(recipe.getCuisine() == null) {
                return false;
            }
            return recipe.getCuisine()
                    .getName()
                    .equalsIgnoreCase(cuisine.toLowerCase());
        };
    }

    private Predicate<Recipe> filterByIngredients(String ingredients) {
        if(ingredients == null || ingredients.isBlank()) {
            return recipe -> true;
        }
        List<String> ingredientsToExclude = Stream.of(ingredients.split(","))
                .map(String::stripTrailing)
                .map(String::stripLeading)
                .map(String::toLowerCase)
                .filter(ingredient -> !ingredient.isBlank())
                .collect(toList());
        if(ingredientsToExclude.isEmpty()) {
            return recipe -> false;
        }
        return recipe -> recipe.getIngredients().stream()
                .noneMatch(ingredient -> ingredientsToExclude
                        .contains(ingredient.getName().toLowerCase()));
    }

    @Override
    public Recipe getRecipeById(Long id) {
        log.info("Get recipe by id: {}", id);
        return recipeRepository.findById(id).orElseThrow(() ->
                new NullPointerException(format("Recipe with id does not exist: %s", id)));
    }
}
