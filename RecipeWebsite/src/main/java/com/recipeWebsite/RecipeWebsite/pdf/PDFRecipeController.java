package com.recipeWebsite.RecipeWebsite.pdf;

import com.lowagie.text.DocumentException;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeApiService;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeDetail;
import com.recipeWebsite.RecipeWebsite.recipe.api.config.RecipeApiConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import retrofit2.Response;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import static org.springframework.http.MediaType.APPLICATION_PDF;

@Controller
@RequiredArgsConstructor
public class PDFRecipeController {

    private final RecipeApiConfig recipeApiConfig;
    private final RecipeApiService recipeApiService;
    private final PDFRecipeGenerator pdfRecipeGenerator;


    @GetMapping("/recipes/download/{recipeId}")
    public ResponseEntity<InputStreamResource> downloadPdfFileWithRecipe(@PathVariable long recipeId)
            throws IOException, DocumentException {
        Response<RecipeDetail> apiResponse = recipeApiService.getRecipeDetail(
                recipeId,
                recipeApiConfig.getKey(),
                recipeApiConfig.getHost()).execute();

        if(!apiResponse.isSuccessful()) {
            throw new IllegalStateException();
        }

        File generatedPDF = pdfRecipeGenerator.generateFile(apiResponse.body());
        InputStreamResource inputResource = new InputStreamResource(
                new FileInputStream(generatedPDF));

        return ResponseEntity.ok()
                .header("Content-Disposition","attachment; filename=recipe.pdf")
                .contentLength(generatedPDF.length())
                .contentType(APPLICATION_PDF)
                .body(inputResource);
    }
}
