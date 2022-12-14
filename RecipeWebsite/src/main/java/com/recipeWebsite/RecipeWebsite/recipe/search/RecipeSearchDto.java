package com.recipeWebsite.RecipeWebsite.recipe.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecipeSearchDto {

    private String foodName;
    private String diet;
    private String excludedIngredients;
    private String cuisine;
    private Integer timeToPrepare;

}
