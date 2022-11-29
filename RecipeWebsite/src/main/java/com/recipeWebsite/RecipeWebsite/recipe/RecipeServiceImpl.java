package com.recipeWebsite.RecipeWebsite.recipe;

import com.recipeWebsite.RecipeWebsite.recipe.api.ApiRecipe;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeApiService;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeIdentifier;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipesIdentifiesResponse;
import com.recipeWebsite.RecipeWebsite.recipe.api.config.RecipeApiConfig;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.Cuisine;
import com.recipeWebsite.RecipeWebsite.recipe.cuisine.CuisineRepository;
import com.recipeWebsite.RecipeWebsite.recipe.diet.Diet;
import com.recipeWebsite.RecipeWebsite.recipe.diet.DietRepository;
import com.recipeWebsite.RecipeWebsite.recipe.search.SearchRecipeForm;
import com.recipeWebsite.RecipeWebsite.user.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import retrofit2.Call;
import retrofit2.Response;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

import static java.util.stream.Collectors.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService {

    private final RecipeRepository recipeRepository;
    private final CuisineRepository cuisineRepository;
    private final DietRepository dietRepository;
    private final RecipeApiService apiRecipeService;
    private final RecipeApiConfig apiConfig;

    @Override
    public List<Recipe> getRecipes(SearchRecipeForm form) {
        return recipeRepository.findAll().stream()
                .filter(filterByFoodName(form.getFoodName()))
                .filter(filterByDiet(form.getDiet()))
                .filter(filterByTime(form.getTimeToPrepare()))
                .filter(filterByCuisine(form.getCuisine()))
                .filter(filterByIngredients(form.getExcludedIngredients()))
                .collect(toList());
    }

    private Predicate<Recipe> filterByFoodName(String foodName) {
        return recipe -> recipe
                .getFoodName()
                .toLowerCase()
                .contains(foodName);
    }

    private Predicate<Recipe> filterByDiet(String diet) {
        return recipe -> {
            if(diet.equals("All")) {
                return true;
            }
            return diet.equals("Vegan") ?
                    recipe.isVegan() :
                    recipe.isVegetarian();
        };
    }

    private Predicate<Recipe> filterByTime(Integer timeToPrepare) {
        return recipe -> {
            if(timeToPrepare == null || timeToPrepare <= 0) {
                return true;
            }
            return recipe.getTimeToPrepare() <= timeToPrepare;
        };
    }

    private Predicate<Recipe> filterByCuisine(String cuisine) {
        return recipe -> {
            if(cuisine.isBlank()) {
                return true;
            }
            long matchedRecipes = recipe.getCuisine().stream()
                    .filter(c -> c
                            .getName()
                            .equals(cuisine))
                    .count();
            return matchedRecipes > 0;
        };
    }

    private Predicate<Recipe> filterByIngredients(String ingredients) {
        Stream<String> ingredientsToExclude = Arrays.stream(
                ingredients
                        .trim()
                        .split("/"));
        return recipe -> true;
    }

    @Override
    public Recipe getRecipeById(Long id) {
        return recipeRepository.findById(id)
                .orElseThrow(() -> new NullPointerException("Recipe with this id does not exist"));
    }

    @Override
    public void saveRecipe(Recipe recipe) {
        recipeRepository.save(recipe);
    }

    @Override
    public void rateRecipe(User user, Recipe recipe) {

    }

    @Async
    @Override
    public void loadInitialData(Set<String> cuisines, Set<String> diets, Set<String> recipes, Integer recipesNumber) {
        log.info("Loading initial recipes into the database...");
        cuisineRepository.saveAll(cuisines.stream()
                .map(Cuisine::new)
                .collect(toSet()));
        dietRepository.saveAll(diets.stream()
                .map(Diet::new)
                .collect(toSet()));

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

        for (ApiRecipe apiRecipe : responseBody) {
            Set<Ingredient> ingredients = apiRecipe.getExtendedIngredients().stream()
                    .map(apiIngredient -> Ingredient.builder()
                            .name(apiIngredient.getName())
                            .amount(apiIngredient.getAmount())
                            .unit(apiIngredient.getUnit())
                            .build())
                    .collect(toSet());

            byte[] recipeImage = convertNetworkImageToBytes(
                    apiRecipe.getImage(),
                    apiRecipe.getImageType());

            Recipe newRecipe = Recipe.builder()
                    .foodName(apiRecipe.getTitle())
                    .timeToPrepare(apiRecipe.getReadyInMinutes())
                    .instructions(apiRecipe.getInstructions())
                    .summary(apiRecipe.getSummary())
                    .ingredients(ingredients)
                    .image(recipeImage)
                    .imageType(apiRecipe.getImageType())
                    .vegan(apiRecipe.isVegan())
                    .vegetarian(apiRecipe.isVegetarian())
                    .build();

            recipes.add(newRecipe);
        }
        return recipes;
    }

    private byte[] convertNetworkImageToBytes(String imageUrl, String imageFormat) throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        URL networkUrl = new URL(imageUrl);
        BufferedImage bufferedImage = ImageIO.read(networkUrl);
        ImageIO.write(bufferedImage, imageFormat, baos);
        return baos.toByteArray();
    }

}
