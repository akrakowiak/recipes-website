package com.recipeWebsite.RecipeWebsite;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HomeController {

    @GetMapping
    public String homeView() {
        return "home";
    }

    @GetMapping("about-application")
    public String aboutApplicationView() {
        return "about-application";
    }
}
