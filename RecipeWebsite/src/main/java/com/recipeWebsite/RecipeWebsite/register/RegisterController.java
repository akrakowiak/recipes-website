package com.recipeWebsite.RecipeWebsite.register;

import com.recipeWebsite.RecipeWebsite.register.exception.UserAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;

@Controller
@RequestMapping("/register")
@PropertySource("classpath:messages.properties")
@RequiredArgsConstructor
public class RegisterController {
    private final RegisterService service;

    @GetMapping
    public String getRegisterForm(@ModelAttribute("form") RegisterForm form) {
        return "register-view";
    }

    @PostMapping
    public String createNewUser(
            @Value("${form.register.success}") String successMessage,
            @Valid @ModelAttribute("form") RegisterForm form,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        if(bindingResult.hasErrors()) {
            return "redirect:/register?invalid-fields-values";
        }

        service.createUser(form);
        redirectAttributes.addFlashAttribute("successMessage", successMessage);
        return "redirect:/login";
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public String handleUserAlreadyExistsException() {
        return "redirect:/register?user-already-exists";
    }
}
