package com.recipeWebsite.RecipeWebsite.recipe;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    @Query(value = """
            SELECT *
            FROM RECIPES
            WHERE USER_ID = :userId""", nativeQuery = true)
    List<Recipe> findRecipesCreatedByUser(@Param("userId") Long userId);

}
