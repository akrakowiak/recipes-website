package com.recipeWebsite.RecipeWebsite.recipe.api;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRecipe {

    private long id;
    private String title;
    private int readyInMinutes;
    private String sourceUrl;
    private String image;
    private String imageType;
    private String summary;
    private double pricePerServing;
    private String instructions;
    private boolean vegan;
    private boolean vegetarian;
    private List<ApiIngredient> extendedIngredients;

}
