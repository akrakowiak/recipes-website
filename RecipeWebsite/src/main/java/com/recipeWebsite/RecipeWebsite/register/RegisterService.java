package com.recipeWebsite.RecipeWebsite.register;

import com.recipeWebsite.RecipeWebsite.register.exception.UserAlreadyExistsException;
import com.recipeWebsite.RecipeWebsite.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void createUser(RegisterForm form) {
        if(userRepository.existsByEmail(form.getEmail())) {
            throw new UserAlreadyExistsException();
        }
        userRepository.save(form.toUser(passwordEncoder));
    }
}
