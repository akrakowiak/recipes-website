package com.recipeWebsite.RecipeWebsite.security;

import com.github.mateuszczyz.login.LoginForm;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.rememberme.TokenBasedRememberMeServices;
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

        LoginForm loginForm = new LoginForm();
        loginForm.setEmail(request.getParameter("email"));
        loginForm.setPassword(request.getParameter(SPRING_SECURITY_FORM_PASSWORD_KEY));
        loginForm.setRememberMe(request.getParameter("remember-me") != null);

        Errors errors = new BeanPropertyBindingResult(loginForm, "form");
        validator.validate(loginForm, errors);

        if(errors.hasErrors()) {
            throw new FieldsConstraintsAuthenticationException();
        }

        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                loginForm.getEmail(), loginForm.getPassword());
        return authenticationManager.authenticate(authToken);
    }
}
