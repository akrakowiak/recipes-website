package com.recipeWebsite.RecipeWebsite.recipe.save;

import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.RecipeRepository;
import com.recipeWebsite.RecipeWebsite.recipe.api.ApiRecipe;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeApiService;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeIdentifier;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipesIdentifiesResponse;
import com.recipeWebsite.RecipeWebsite.recipe.api.config.RecipeApiConfig;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.Cuisine;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.CuisineService;
import com.recipeWebsite.RecipeWebsite.recipe.ingredient.Ingredient;
import com.recipeWebsite.RecipeWebsite.mapper.RecipeMapper;
import com.recipeWebsite.RecipeWebsite.recipe.unit.Unit;
import com.recipeWebsite.RecipeWebsite.recipe.unit.UnitService;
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

import static com.recipeWebsite.RecipeWebsite.utils.ImageUtils.convertNetworkImageToBytes;
import static java.util.stream.Collectors.*;
import static java.util.stream.Collectors.toList;

@Slf4j
@Service
@RequiredArgsConstructor
public class RecipeSaveServiceImpl implements RecipeSaveService {

    private final RecipeMapper recipeMapper;
    private final RecipeRepository recipeRepository;
    private final CuisineService cuisineService;
    private final UnitService unitService;
    private final RecipeApiService apiService;
    private final RecipeApiConfig apiConfig;
    private final Validator validator;

    @Override
    @Transactional
    public void saveRecipe(RecipeSaveDto recipeSaveDto, Long userId) {
        log.info("Save recipe: {}", recipeSaveDto);
        Recipe toSave = recipeMapper.mapToRecipe(recipeSaveDto, userId);
        recipeRepository.save(toSave);
    }

    @Async
    @Override
    public void saveInitialData(Set<String> cuisines,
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
            Call<RecipesIdentifiesResponse> apiRequest = apiService.getRecipes(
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
        Call<List<ApiRecipe>> apiRequest = apiService.getRecipesBulkData(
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
