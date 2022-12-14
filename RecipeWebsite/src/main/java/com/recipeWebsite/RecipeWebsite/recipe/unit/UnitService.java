package com.recipeWebsite.RecipeWebsite.recipe.unit;

import java.util.List;

public interface UnitService {

    List<Unit> getUnits();

    Unit getUnit(String name);

    void saveAll(Iterable<Unit> units);

}
