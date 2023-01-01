package com.recipeWebsite.RecipeWebsite.recipe.image;

import com.recipeWebsite.RecipeWebsite.mapper.RecipeMapper;
import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.search.RecipeSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import static org.springframework.http.HttpHeaders.LOCATION;
import static org.springframework.http.HttpStatus.PERMANENT_REDIRECT;
import static org.springframework.http.MediaType.*;
import static org.springframework.web.servlet.support.ServletUriComponentsBuilder.fromCurrentContextPath;

@Controller
@RequestMapping("/recipes/image")
@RequiredArgsConstructor
public class ImageController {

    private final RecipeSearchService recipeSearchingService;
    private final RecipeMapper recipeMapper;

    @GetMapping("/{id}")
    public ResponseEntity<?> getRecipeImage(@PathVariable Long id) {
        Recipe recipe = recipeSearchingService.getRecipeById(id);
        byte[] image = recipe.getImage();
        if (image == null || image.length == 0) {
            String redirectionURL = fromCurrentContextPath().build().toUriString()
                    + "/resources/assets/images/empty-image.png";
            return ResponseEntity
                    .status(PERMANENT_REDIRECT)
                    .header(LOCATION, redirectionURL)
                    .build();
        }
        String imageType = recipe.getImageType();
        return ResponseEntity.ok()
                .contentType(valueOf(
                        imageType.equalsIgnoreCase("png") ?
                        IMAGE_PNG_VALUE :
                        IMAGE_JPEG_VALUE))
                .body(image);
    }
}
