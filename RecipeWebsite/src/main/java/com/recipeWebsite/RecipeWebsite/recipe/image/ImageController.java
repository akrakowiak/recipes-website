package com.recipeWebsite.RecipeWebsite.recipe.image;

import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import static org.springframework.http.MediaType.*;

@Controller
@RequestMapping("/recipes/image")
@RequiredArgsConstructor
public class ImageController {

    private final RecipeService recipeService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getRecipeImage(@PathVariable Long id) {
        Recipe recipe = recipeService.getRecipeById(id);
        byte[] image = recipe.getImage();
        if (image == null || image.length == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(valueOf(recipe.getImageType().equals("png") ?
                        IMAGE_PNG_VALUE :
                        IMAGE_JPEG_VALUE))
                .body(image);
    }
}
