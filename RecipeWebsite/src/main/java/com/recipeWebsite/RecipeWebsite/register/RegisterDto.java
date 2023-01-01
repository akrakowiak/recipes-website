package com.recipeWebsite.RecipeWebsite.register;

import com.recipeWebsite.RecipeWebsite.register.validation.ConfirmPassword;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;


@Getter
@Setter
@ConfirmPassword
public class RegisterDto {

    @Email
    @NotEmpty
    private String email;
    @NotEmpty
    private String password;
    @NotEmpty
    private String confirmPassword;
}
