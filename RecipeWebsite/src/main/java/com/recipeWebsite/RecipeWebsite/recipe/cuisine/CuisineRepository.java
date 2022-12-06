package com.recipeWebsite.RecipeWebsite.recipe.cuisine;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CuisineRepository extends JpaRepository<Cuisine, Long> {

    Cuisine findByName(String name);

}
