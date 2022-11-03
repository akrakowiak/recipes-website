package com.recipeWebsite.RecipeWebsite.recipe.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface RecipeApiService {

    @Headers({
            "X-RapidAPI-Key: 0d98c18aebmsh240ba79a33a1be3p11ff14jsn2cf271c114ef",
            "X-RapidAPI-Host: spoonacular-recipe-food-nutrition-v1.p.rapidapi.com"})
    @GET("search")
    Call<SearchRecipeResult> searchRecipes(
                                @Query("query") String query,
                                @Query("diet") String diet,
                                @Query("excludeIngredients") String excludeIngredients,
                                @Query("intolerances") String intolerances,
                                @Query("cuisine") String cuisine,
                                @Query("number") Integer number);

    @Headers({
            "X-RapidAPI-Key: 0d98c18aebmsh240ba79a33a1be3p11ff14jsn2cf271c114ef",
            "X-RapidAPI-Host: spoonacular-recipe-food-nutrition-v1.p.rapidapi.com"})
    @GET("{recipeId}/information")
    Call<RecipeDetail> getRecipeDetail(@Path("recipeId") long recipeId);
}
