package com.recipeWebsite.RecipeWebsite.recipe.recognize;

import com.recipeWebsite.RecipeWebsite.recipe.api.RecipeApiService;
import com.recipeWebsite.RecipeWebsite.recipe.api.config.RecipeApiConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import retrofit2.Response;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.Optional;

@Slf4j
@Controller
@RequestMapping("/recognize-food")
@RequiredArgsConstructor
public class RecognizeFoodController {
    private final RecipeApiConfig recipeApiConfig;
    private final RecipeApiService recipeApiService;

    @GetMapping
    public String getRecognizeFoodView() {
        return "recognize-food-view";
    }

    @PostMapping
    public String recognizeFoodFromImage(@RequestParam("image") MultipartFile image) throws IOException {
        String fileName = image.getOriginalFilename();
        File targetFile = new File(
                Optional.ofNullable(fileName)
                        .orElse(String.valueOf(new Date().getTime()))
        );

        if (targetFile.createNewFile()) {
            log.info("temporary image file {} created", fileName);
        }

        image.transferTo(targetFile);
        RequestBody requestFile = RequestBody.create(MediaType.parse("multipart/form-data"), targetFile);
        MultipartBody.Part requestBody = MultipartBody.Part.createFormData("image", fileName, requestFile);
        Response<RecognizonFoodResult> apiResponse = recipeApiService.recognizeFoodImage(
                requestBody,
                recipeApiConfig.getKey(),
                recipeApiConfig.getHost()).execute();

        if (targetFile.delete()) {
            log.info("temporary image file {} deleted", fileName);
        }
        return "redirect:/recognize-food/result";
    }
}
