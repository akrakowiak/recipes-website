package com.recipeWebsite.RecipeWebsite.recipe.api;

import com.recipeWebsite.RecipeWebsite.recipe.recognize.RecognizonFoodResult;
import okhttp3.MultipartBody;
import org.springframework.web.multipart.MultipartFile;
import retrofit2.Call;
import retrofit2.http.*;

public interface RecipeApiService {

    @GET("recipes/search")
    Call<SearchRecipeResult> searchRecipes(@Query("query") String query,
                                           @Query("diet") String diet,
                                           @Query("excludeIngredients") String excludeIngredients,
                                           @Query("intolerances") String intolerances,
                                           @Query("cuisine") String cuisine,
                                           @Query("number") Integer number,
                                           @Header("X-RapidAPI-Key") String apiKey,
                                           @Header("X-RapidAPI-Host") String apiHost);

    @GET("recipes/{recipeId}/information")
    Call<RecipeDetail> getRecipeDetail(@Path("recipeId") long recipeId,
                                       @Header("X-RapidAPI-Key") String apiKey,
                                       @Header("X-RapidAPI-Host") String apiHost);

    @Multipart
    @POST("food/images/analyze")
    Call<RecognizonFoodResult> recognizeFoodImage(@Part MultipartBody.Part image,
                                                  @Header("X-RapidAPI-Key") String apiKey,
                                                  @Header("X-RapidAPI-Host") String apiHost);
}
