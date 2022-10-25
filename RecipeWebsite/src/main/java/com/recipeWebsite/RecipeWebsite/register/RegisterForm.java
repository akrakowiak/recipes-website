package com.recipeWebsite.RecipeWebsite.register;

import com.recipeWebsite.RecipeWebsite.register.validation.ConfirmPassword;
import com.recipeWebsite.RecipeWebsite.user.User;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;


@Getter
@Setter
@ConfirmPassword
public class RegisterForm {

    @Email
    @NotEmpty
    private String email;

    @NotEmpty
    private String username;

    @NotEmpty
    private String password;

    @NotEmpty
    private String confirmPassword;

    public User toUser(PasswordEncoder passwordEncoder) {
        var entity = new User();
        entity.setEmail(email);
        entity.setPassword(passwordEncoder.encode(password));
        entity.setLocked(false);
        return entity;
    }
}
