package com.recipeWebsite.RecipeWebsite.recipe.unit;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UnitServiceImpl implements UnitService {

    private final UnitRepository repository;

    @Override
    public void saveAll(Iterable<Unit> units) {
        repository.saveAll(units);
    }

    @Override
    public List<Unit> getUnits() {
        return repository.findAll();
    }

    @Override
    public Unit getUnit(String name) {
        return repository.findByName(name);
    }
}
