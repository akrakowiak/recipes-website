package com.recipeWebsite.RecipeWebsite.security;

import org.springframework.security.core.AuthenticationException;


public class FieldsConstraintsAuthenticationException extends AuthenticationException {

    public FieldsConstraintsAuthenticationException() {
        super("");
    }
}
