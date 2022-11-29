package com.recipeWebsite.RecipeWebsite.recipe.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

import java.util.List;

public interface RecipeApiService {

    @GET("recipes/search")
    Call<RecipesIdentifiesResponse> getRecipes(@Query("query") String query,
                                               @Query("number") Integer number,
                                               @Header("X-RapidAPI-Key") String apiKey,
                                               @Header("X-RapidAPI-Host") String apiHost);

    @GET("recipes/informationBulk")
    Call<List<ApiRecipe>> getRecipesBulkData(@Query("ids") String identifiers,
                                                @Header("X-RapidAPI-Key") String apiKey,
                                                @Header("X-RapidAPI-Host") String apiHost);
}
