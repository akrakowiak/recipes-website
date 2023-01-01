package com.recipeWebsite.RecipeWebsite.recipe.dto;

import com.recipeWebsite.RecipeWebsite.recipe.ingredient.IngredientReadDto;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@Getter
public class RecipeReadDto {

    private Long id;
    private String foodName;
    private Integer timeToPrepare;
    private boolean vegan;
    private boolean vegetarian;
    private byte[] image;
    private String imageType;
    private String cuisine;
    private String instructions;
    private String summary;
    private List<IngredientReadDto> ingredients;
    private Double ratingsValue;
    private Integer ratingsCount;
}
