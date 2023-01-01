package com.recipeWebsite.RecipeWebsite.mapper;

import com.recipeWebsite.RecipeWebsite.register.RegisterDto;
import com.recipeWebsite.RecipeWebsite.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserMapper {
    private final PasswordEncoder passwordEncoder;

    public User mapToUser(RegisterDto registerDto) {
        return User.builder()
                .email(registerDto.getEmail())
                .password(passwordEncoder.encode(registerDto.getPassword()))
                .build();
    }
}
