package com.recipeWebsite.RecipeWebsite.recipe.rating;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
public class RatingAddDto {

    @Min(1) @Max(5)
    private Integer ratingValue;

    @NotBlank(message = "Description must not be empty")
    private String description;
}
