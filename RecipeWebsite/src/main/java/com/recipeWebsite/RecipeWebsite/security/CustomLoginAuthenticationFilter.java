package com.recipeWebsite.RecipeWebsite.security;

import com.recipeWebsite.RecipeWebsite.login.LoginDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@RequiredArgsConstructor
public class CustomLoginAuthenticationFilter extends UsernamePasswordAuthenticationFilter {
    private final AuthenticationManager authenticationManager;
    private final Validator validator;

    @Override
    public Authentication attemptAuthentication(
            HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {

        LoginDto loginDto = LoginDto.builder()
                .email(request.getParameter("email"))
                .password(request.getParameter("password"))
                .rememberMe(request.getParameter("remember-me") != null)
                .build();

        Errors errors = new BeanPropertyBindingResult(loginDto, "loginDto");
        validator.validate(loginDto, errors);
        if(errors.hasErrors()) {
            throw new FieldsConstraintsAuthenticationException();
        }

        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                loginDto.getEmail(), loginDto.getPassword());
        return authenticationManager.authenticate(authToken);
    }
}
