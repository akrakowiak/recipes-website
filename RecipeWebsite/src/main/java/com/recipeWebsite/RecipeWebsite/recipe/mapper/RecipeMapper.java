package com.recipeWebsite.RecipeWebsite.recipe.mapper;

import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.RecipeReadDto;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.Cuisine;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.CuisineService;
import com.recipeWebsite.RecipeWebsite.recipe.ingredient.Ingredient;
import com.recipeWebsite.RecipeWebsite.recipe.ingredient.IngredientReadDto;
import com.recipeWebsite.RecipeWebsite.recipe.rating.Rating;
import com.recipeWebsite.RecipeWebsite.recipe.save.RecipeSaveDto;
import com.recipeWebsite.RecipeWebsite.recipe.unit.UnitService;
import com.recipeWebsite.RecipeWebsite.user.User;
import com.recipeWebsite.RecipeWebsite.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class RecipeMapper {

    private final CuisineService cuisineService;
    private final UnitService unitService;
    private final UserDetailsService userService;
    private final IngredientMapper ingredientMapper;

    public Recipe mapToRecipe(RecipeSaveDto recipeSaveDto, Long userId) throws IOException {

        User currentUser = (User) ((UserService) userService).loadUserById(userId);
        Cuisine foodCuisine = cuisineService.getCuisine(recipeSaveDto.getCuisine());

        List<Ingredient> foodIngredients = recipeSaveDto.getIngredients().stream()
                .filter(ingredientSaveDto ->
                        ingredientSaveDto.getName() != null &&
                        ingredientSaveDto.getUnit() != null &&
                        ingredientSaveDto.getAmount() != null &&
                        !ingredientSaveDto.getUnit().isBlank() &&
                        !ingredientSaveDto.getName().isBlank() &&
                        ingredientSaveDto.getAmount() > 0)
                .map(ingredientSaveDto -> Ingredient.builder()
                        .name(ingredientSaveDto.getName())
                        .amount(ingredientSaveDto.getAmount())
                        .unit(unitService.getUnit(ingredientSaveDto.getUnit()))
                        .build())
                .collect(Collectors.toList());

        return Recipe.builder()
                .foodName(recipeSaveDto.getFoodName())
                .timeToPrepare(recipeSaveDto.getTimeToPrepare())
                .image(recipeSaveDto.getImage().getBytes())
                .imageType(recipeSaveDto.getImage().getContentType())
                .vegan(recipeSaveDto.getDiet().equalsIgnoreCase("vegan"))
                .vegetarian(recipeSaveDto.getDiet().equalsIgnoreCase("vegetarian"))
                .cuisine(foodCuisine)
                .instructions(recipeSaveDto.getInstructions())
                .summary(recipeSaveDto.getSummary())
                .ingredients(foodIngredients)
//                .ratings(List.of())
                .createdBy(currentUser)
                .build();
    }

    public RecipeReadDto mapToDto(Recipe recipe) {
        List<IngredientReadDto> ingredientReadDtoList = recipe.getIngredients().stream()
                .map(ingredientMapper::mapToDto)
                .collect(Collectors.toList());
//        Double recipeRating = recipe.getRatings().stream()
//                .mapToDouble(Rating::getValue)
//                .average()
//                .orElse(0);

        String summary = recipe.getSummary().replaceAll("<[^>]*>", "");
        return RecipeReadDto.builder()
                .id(recipe.getId())
                .foodName(recipe.getFoodName())
                .timeToPrepare(recipe.getTimeToPrepare())
                .image(recipe.getImage())
                .imageType(recipe.getImageType())
                .vegan(recipe.isVegan())
                .vegetarian(recipe.isVegetarian())
//                .cuisine(recipe.getCuisine().getName())
                .ingredients(ingredientReadDtoList)
                .summary(summary)
                .instructions(recipe.getInstructions())
//                .ratings(0)
                .build();
    }
}
