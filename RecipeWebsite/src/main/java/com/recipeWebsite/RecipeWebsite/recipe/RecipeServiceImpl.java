package com.recipeWebsite.RecipeWebsite.recipe;

import com.recipeWebsite.RecipeWebsite.recipe.api.ApiRecipe;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeApiService;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeIdentifier;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipesIdentifiesResponse;
import com.recipeWebsite.RecipeWebsite.recipe.api.config.RecipeApiConfig;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.Cuisine;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.CuisineService;
import com.recipeWebsite.RecipeWebsite.recipe.ingredient.Ingredient;
import com.recipeWebsite.RecipeWebsite.recipe.mapper.RecipeMapper;
import com.recipeWebsite.RecipeWebsite.recipe.save.RecipeSaveDto;
import com.recipeWebsite.RecipeWebsite.recipe.search.RecipeSearchDto;
import com.recipeWebsite.RecipeWebsite.recipe.unit.Unit;
import com.recipeWebsite.RecipeWebsite.recipe.unit.UnitService;
import com.recipeWebsite.RecipeWebsite.user.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import retrofit2.Call;
import retrofit2.Response;

import javax.validation.ConstraintViolation;
import javax.validation.Validator;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

import static com.recipeWebsite.RecipeWebsite.utils.ImageUtils.convertNetworkImageToBytes;
import static java.lang.String.format;
import static java.util.stream.Collectors.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService {

    private final RecipeRepository recipeRepository;
    private final CuisineService cuisineService;
    private final UnitService unitService;
    private final RecipeApiService apiRecipeService;
    private final RecipeApiConfig apiConfig;
    private final RecipeMapper recipeMapper;
    private final Validator validator;

    @Override
    public List<Recipe> getRecipes(RecipeSearchDto form) {
        return recipeRepository.findAll().stream()
                .filter(filterByFoodName(form.getFoodName()))
                .filter(filterByDiet(form.getDiet()))
                .filter(filterByTime(form.getTimeToPrepare()))
                .filter(filterByCuisine(form.getCuisine()))
                .filter(filterByIngredients(form.getExcludedIngredients()))
                .collect(toList());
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
    public RecipeReadDto getRecipeById(Long id) {
        log.info("Get recipe by id: {}", id);
        Recipe recipe = recipeRepository.findById(id).orElseThrow(() ->
                new NullPointerException(format("Recipe with id does not exist: %s", id)));
        return recipeMapper.mapToDto(recipe);
    }

    @Transactional
    @Override
    public void saveRecipe(RecipeSaveDto recipeSaveDto, Long userId) throws IOException {
        log.info("Save recipe: {}", recipeSaveDto);
        Recipe toSave = recipeMapper.mapToRecipe(recipeSaveDto, userId);
        recipeRepository.save(toSave);
    }

    @Override
    public void rateRecipe(User user, Long recipeId) {
        log.info("Rate recipe by user: user {}, recipe {}", user.getId(), recipeId);
    }

    @Override
    public List<RecipeReadDto> getRecipesCreatedByUser(Long userId) {
        log.info("Get recipes created by user: userId {}", userId);
        List<Recipe> recipes = recipeRepository.findRecipesCreatedByUser(userId);
        return recipes.stream()
                .map(recipeMapper::mapToDto)
                .collect(toList());
    }

    @Async
    @Override
    public void loadInitialData(Set<String> cuisines,
                                Set<String> recipes, Set<String> units, Integer recipesNumber) {
        log.info("Loading initial recipes into the database");
        cuisineService.saveAll(cuisines.stream()
                .map(Cuisine::new)
                .collect(toSet()));
        unitService.saveAll(units.stream()
                .map(Unit::new)
                .collect(toList()));

        try {
            Set<Long> recipeIdentifiers = getRecipesIdentifiers(recipes, recipesNumber);
            Set<Recipe> initialRecipes = getInitialRecipes(recipeIdentifiers);
            recipeRepository.saveAll(initialRecipes);
            log.info("Initial recipes has been added to the database");
        } catch (Exception e) {
            log.error("Could not load initial recipes data into the database");
            e.printStackTrace();
        }
    }

    private Set<Long> getRecipesIdentifiers(Set<String> recipes, Integer recipesNumber) throws IOException {
        Set<Long> identifiers = new HashSet<>();
        for (String recipe : recipes) {
            Call<RecipesIdentifiesResponse> apiRequest = apiRecipeService.getRecipes(
                    recipe,
                    recipesNumber,
                    apiConfig.getKey(),
                    apiConfig.getHost());
            Response<RecipesIdentifiesResponse> apiResponse = apiRequest.execute();
            if (!apiResponse.isSuccessful()) {
                throw new IOException("could not connect with api");
            }

            RecipesIdentifiesResponse responseBody = null;
            if ((responseBody = apiResponse.body()) == null) {
                throw new IOException("something went wrong with fetching response body");
            }

            for (RecipeIdentifier apiRecipe : responseBody.getResults()) {
                identifiers.add(apiRecipe.getId());
            }
        }
        return identifiers;
    }

    private Set<Recipe> getInitialRecipes(Set<Long> recipeIdentifiers) throws Exception {
        Set<Recipe> recipes = new HashSet<>();
        String identifiers = recipeIdentifiers.stream()
                .map(String::valueOf)
                .collect(joining(","));
        Call<List<ApiRecipe>> apiRequest = apiRecipeService.getRecipesBulkData(
                identifiers,
                apiConfig.getKey(),
                apiConfig.getHost());
        Response<List<ApiRecipe>> apiResponse = apiRequest.execute();
        if (!apiResponse.isSuccessful()) {
            throw new IOException("could not connect with api");
        }

        List<ApiRecipe> responseBody;
        if ((responseBody = apiResponse.body()) == null) {
            throw new IOException("something went wrong with fetching response body");
        }

        List<Unit> availableUnits = unitService.getUnits();
        for (ApiRecipe apiRecipe : responseBody) {
            List<Ingredient> ingredients = apiRecipe.getExtendedIngredients().stream()
                    .map(apiIngredient -> {
                        return Ingredient.builder()
                                .name(apiIngredient.getName())
                                .amount(apiIngredient.getAmount())
                                .unit(null)
                                .build();
                    })
                    .collect(toList());

            byte[] recipeImage = convertNetworkImageToBytes(
                    apiRecipe.getImage(),
                    apiRecipe.getImageType());

            String summary = apiRecipe
                    .getSummary()
                    .replaceAll("<[^>]*>", "");
            String instructions = apiRecipe.getInstructions()
                    .replaceAll("<[^>]*>", "");
            Recipe newRecipe = Recipe.builder()
                    .foodName(apiRecipe.getTitle())
                    .timeToPrepare(apiRecipe.getReadyInMinutes())
                    .instructions(instructions)
                    .summary(summary)
                    .ingredients(ingredients)
                    .image(recipeImage)
                    .imageType(apiRecipe.getImageType())
                    .vegan(apiRecipe.isVegan())
                    .vegetarian(apiRecipe.isVegetarian())
                    .build();

            Set<ConstraintViolation<Recipe>> errors = validator.validate(newRecipe);
            if(errors.isEmpty()) {
                recipes.add(newRecipe);
            }
        }
        return recipes;
    }

}
