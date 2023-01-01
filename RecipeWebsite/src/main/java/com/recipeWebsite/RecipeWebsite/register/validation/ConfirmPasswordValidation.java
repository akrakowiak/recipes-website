package com.recipeWebsite.RecipeWebsite.register.validation;

import com.recipeWebsite.RecipeWebsite.register.RegisterDto;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class ConfirmPasswordValidation implements ConstraintValidator<ConfirmPassword, RegisterDto> {

    @Override
    public boolean isValid(RegisterDto value, ConstraintValidatorContext context) {
        return value.getPassword().equals(value.getConfirmPassword());
    }
}
