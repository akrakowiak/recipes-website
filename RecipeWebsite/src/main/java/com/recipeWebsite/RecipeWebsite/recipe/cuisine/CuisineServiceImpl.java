package com.recipeWebsite.RecipeWebsite.recipe.cuisine;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CuisineServiceImpl implements CuisineService {

    private final CuisineRepository repository;

    @Override
    public List<String> getCuisines() {
        return repository.findAll()
                .stream()
                .map(Cuisine::getName)
                .collect(Collectors.toList());
    }

}
