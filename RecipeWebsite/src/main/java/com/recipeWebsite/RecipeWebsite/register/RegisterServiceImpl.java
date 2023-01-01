package com.recipeWebsite.RecipeWebsite.register;

import com.recipeWebsite.RecipeWebsite.mapper.UserMapper;
import com.recipeWebsite.RecipeWebsite.register.exception.UserAlreadyExistsException;
import com.recipeWebsite.RecipeWebsite.user.User;
import com.recipeWebsite.RecipeWebsite.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterServiceImpl implements RegisterService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public void createUser(RegisterDto registerDto) {
        if(userRepository.existsByEmail(registerDto.getEmail())) {
            throw new UserAlreadyExistsException();
        }

        User userToSave = userMapper.mapToUser(registerDto);
        userRepository.save(userToSave);
    }
}
