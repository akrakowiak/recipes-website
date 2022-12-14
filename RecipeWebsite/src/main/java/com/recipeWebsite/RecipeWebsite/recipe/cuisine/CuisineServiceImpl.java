package com.recipeWebsite.RecipeWebsite.recipe.cuisine;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CuisineServiceImpl implements CuisineService {

    private final CuisineRepository repository;


    @Override
    public List<Cuisine> getCuisines() {
        return repository.findAll();
    }

    @Override
    public Cuisine getCuisine(String name) {
        if(name == null || name.isBlank()) {
            return null;
        }
        return repository.findByName(name);
    }

    @Override
    public void saveAll(Iterable<Cuisine> cuisines) {
        repository.saveAll(cuisines);
    }

}
