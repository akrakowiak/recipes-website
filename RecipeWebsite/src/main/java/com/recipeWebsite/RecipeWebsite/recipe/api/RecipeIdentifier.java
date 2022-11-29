package com.recipeWebsite.RecipeWebsite.recipe.api;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecipeIdentifier {
    private long id;
    private String title;
}
