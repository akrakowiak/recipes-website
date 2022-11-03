package com.recipeWebsite.RecipeWebsite.recipe.api.config;

import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeApiService;
import lombok.RequiredArgsConstructor;
import okhttp3.OkHttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Configuration
@RequiredArgsConstructor
public class RetrofitClientConfig {
    private final RecipeApiConfig recipeApiConfig;

    @Bean
    public Retrofit retrofitClient() {
        OkHttpClient httpClient = new OkHttpClient();
        return new Retrofit.Builder()
                .baseUrl(recipeApiConfig.getUrl())
                .addConverterFactory(GsonConverterFactory.create())
                .client(httpClient)
                .build();
    }

    @Bean
    public RecipeApiService recipeApiService() {
        return retrofitClient().create(RecipeApiService.class);
    }
}
