package com.recipeWebsite.RecipeWebsite.recipe.diet;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DietServiceImpl implements DietService {

    private final DietRepository repository;

    @Override
    public List<String> getDiets() {
        return repository.findAll()
                .stream()
                .map(Diet::getName)
                .collect(Collectors.toList());
    }

}
