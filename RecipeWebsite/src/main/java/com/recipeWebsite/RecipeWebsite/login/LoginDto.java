package com.recipeWebsite.RecipeWebsite.login;

import lombok.Builder;
import lombok.Getter;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;

@Getter
@Builder
public class LoginDto {

    @Email
    @NotEmpty
    private String email;
    @NotEmpty
    private String password;
    private boolean rememberMe;
}
