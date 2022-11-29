package com.recipeWebsite.RecipeWebsite.recipe.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchRecipeForm {

    @NotEmpty(message = "{search-recipes.empty-food-name}")
    private String foodName;
    private String diet;
    private String excludedIngredients;
    private String cuisine;
    private Integer timeToPrepare;

}
