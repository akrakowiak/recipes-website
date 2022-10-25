package com.recipeWebsite.RecipeWebsite.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@RequiredArgsConstructor
public class LoginAuthenticationFailureHandler implements AuthenticationFailureHandler {

    @Override
    public void onAuthenticationFailure(
            HttpServletRequest request, HttpServletResponse response, AuthenticationException exception)
            throws IOException {

        if (exception instanceof FieldsConstraintsAuthenticationException) {
            response.sendRedirect("/login?invalid-fields-values");
            return;
        }

        if (exception instanceof BadCredentialsException) {
            response.sendRedirect("/login?bad-credentials");
            return;
        }

        if (exception instanceof DisabledException) {
            response.sendRedirect("/login?account-disabled");
            return;
        }

        if (exception instanceof LockedException) {
            response.sendRedirect("/login?account-locked");
            return;
        }

        response.sendRedirect("/login?unknown-error");
    }
}
