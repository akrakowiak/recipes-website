package com.recipeWebsite.RecipeWebsite.recipe.save.validation;

import org.springframework.web.multipart.MultipartFile;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ImageTypeValidation implements ConstraintValidator<ImageType, MultipartFile> {

    private List<String> availableImageTypes;

    @Override
    public void initialize(ImageType constraintAnnotation) {
        availableImageTypes = Arrays.stream(constraintAnnotation.availableTypes())
                .map(String::toLowerCase)
                .collect(Collectors.toList());
    }

    @Override
    public boolean isValid(MultipartFile imageFile, ConstraintValidatorContext context) {
        String imageType = imageFile.getContentType();
        if(imageFile.isEmpty()) {
            return true;
        }
        assert imageType != null;
        int index = imageType.indexOf("/") + 1;
        imageType = imageType.substring(index).toLowerCase();
        return availableImageTypes.contains(imageType);
    }
}
