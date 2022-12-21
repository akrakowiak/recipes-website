package com.recipeWebsite.RecipeWebsite.recipe.pdf;

import com.lowagie.text.DocumentException;
import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.recipe.RecipeReadDto;
import com.recipeWebsite.RecipeWebsite.recipe.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import static org.springframework.http.MediaType.APPLICATION_PDF;

@Controller
@RequiredArgsConstructor
public class PDFRecipeController {

    private final RecipeService recipeService;
    private final PDFRecipeGenerator pdfRecipeGenerator;

    @GetMapping("/recipes/download/{id}")
    public ResponseEntity<InputStreamResource> downloadPdfFileWithRecipe(@PathVariable long id)
            throws IOException, DocumentException {
        RecipeReadDto recipe = recipeService.getRecipeById(id);
        File generatedPDF = pdfRecipeGenerator.generateFile(recipe);
        InputStreamResource inputResource = new InputStreamResource(
                new FileInputStream(generatedPDF));

        return ResponseEntity.ok()
                .header("Content-Disposition","attachment; filename=recipe.pdf")
                .contentLength(generatedPDF.length())
                .contentType(APPLICATION_PDF)
                .body(inputResource);
    }
}
