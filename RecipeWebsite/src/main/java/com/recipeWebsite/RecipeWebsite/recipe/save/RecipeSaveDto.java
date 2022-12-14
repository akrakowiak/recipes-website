package com.recipeWebsite.RecipeWebsite.recipe.save;

import com.recipeWebsite.RecipeWebsite.recipe.ingredient.IngredientSaveDto;
import com.recipeWebsite.RecipeWebsite.recipe.save.validation.ImageType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.util.Arrays;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class RecipeSaveDto {

    private static final int MAX_INGREDIENTS_PER_RECIPE = 15;

    @NotEmpty(message = "{form.recipe.save.food-name.empty}")
    private String foodName;
    @NotNull(message = "{form.recipe.save.time-to-prepare.not-null}")
    @Positive(message = "{form.recipe.save.time-to-prepare.positive}")
    private Integer timeToPrepare;
    @ImageType(message = "{form.recipe.save.image.invalid-type}",
            availableTypes = {"png", "jpeg", "jpg"})
    private MultipartFile image;
    private String diet;
    private String cuisine;
    @NotEmpty(message = "{form.recipe.save.instructions.not-empty}")
    private String instructions;
    @NotEmpty(message = "{form.recipe.save.summary.not-empty}")
    private String summary;
    private List<IngredientSaveDto> ingredients = Arrays.asList(new IngredientSaveDto[MAX_INGREDIENTS_PER_RECIPE]);

}
