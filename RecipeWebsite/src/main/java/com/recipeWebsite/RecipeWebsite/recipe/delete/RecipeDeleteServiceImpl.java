package com.recipeWebsite.RecipeWebsite.recipe.delete;

import com.recipeWebsite.RecipeWebsite.recipe.RecipeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RecipeDeleteServiceImpl implements RecipeDeleteService {

    private final RecipeRepository recipeRepository;

    @Override
    public void deleteRecipe(Long recipeId) {
        recipeRepository.deleteById(recipeId);
    }
}
