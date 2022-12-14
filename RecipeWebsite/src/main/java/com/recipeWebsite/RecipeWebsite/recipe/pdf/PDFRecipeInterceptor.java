package com.recipeWebsite.RecipeWebsite.recipe.pdf;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.util.Arrays;

@Slf4j
@Component
@RequiredArgsConstructor
public class PDFRecipeInterceptor implements HandlerInterceptor {

    private final ServletContext servletContext;

    @Override
    public void postHandle(
            HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) {

        if(!request.getServletPath().contains("/recipes/download")) {
            return;
        }

        File servletDirectory = new File(servletContext.getRealPath("/"));
        File[] generatedFiles = servletDirectory.listFiles();

        if(generatedFiles == null) {
            return;
        }

        Arrays.stream(generatedFiles)
                .filter(file -> file.getName().endsWith(".pdf"))
                .forEach(file -> {
                    if(file.delete()) {
                        log.info("pdf file removed (name = {})", file.getName());
                    }
                });
    }
}
