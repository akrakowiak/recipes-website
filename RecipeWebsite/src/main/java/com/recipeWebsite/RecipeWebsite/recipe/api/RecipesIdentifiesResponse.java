package com.recipeWebsite.RecipeWebsite.recipe.api;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecipesIdentifiesResponse {
    private List<RecipeIdentifier> results;
    private String baseUri;
    private int offset;
    private int number;
    private int totalResults;
    private long processingTimeMs;
    private long expires;
    private boolean isStale;
}
