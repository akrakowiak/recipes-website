package com.recipeWebsite.RecipeWebsite.pdf;

import com.itextpdf.text.DocumentException;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeApiService;
import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeDetail;
import com.recipeWebsite.RecipeWebsite.recipe.api.config.RecipeApiConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import retrofit2.Response;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

@Controller
@RequiredArgsConstructor
public class PDFRecipeController {
    private final RecipeApiConfig recipeApiConfig;
    private final RecipeApiService recipeApiService;
    private final PDFRecipeGenerator pdfRecipeGenerator;

    @GetMapping("/download/{recipeId}")
    public ResponseEntity<InputStreamResource> downloadPdfFileWithRecipe(@PathVariable long recipeId)
            throws IOException, com.lowagie.text.DocumentException {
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
                .header("Content-Disposition",
                        String.format("attachment; filename=\"%s\"", generatedPDF.getName()))
                .contentLength(generatedPDF.length())
                .contentType(MediaType.APPLICATION_PDF)
                .body(inputResource);
    }
}
