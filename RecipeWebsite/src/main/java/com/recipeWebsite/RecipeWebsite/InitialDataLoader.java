package com.recipeWebsite.RecipeWebsite;

import com.recipeWebsite.RecipeWebsite.recipe.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class InitialDataLoader {

    // number of the recipes which will be retrieved from the api for each food type
    private static final Integer RECIPES_NUMBER = 5;
    private static final Set<String> CUISINES = Set.of(
            "african",
            "chinese",
            "japanese",
            "korean",
            "vietnamese",
            "thai",
            "indian",
            "british",
            "irish",
            "french",
            "italian",
            "mexican",
            "spanish",
            "middle eastern",
            "jewish",
            "american",
            "cajun",
            "southern",
            "greek",
            "german",
            "nordic",
            "eastern european",
            "caribbean",
            "latin american");

    private static final Set<String> DIETS = Set.of(
            "Vegan",
            "Vegetarian");

    private static final Set<String> RECIPES_TO_RETRIEVE = Set.of(
            "pizza"
//            "burger"
//            "sushi",
//            "kebab",
//            "pasta",
//            "chicken"
    );

    private final RecipeService recipeService;

    @EventListener(ApplicationReadyEvent.class)
    public void loadDataIntoDatabase() {
        recipeService.loadInitialData(
                CUISINES,
                DIETS,
//                RECIPES_TO_RETRIEVE,
                Set.of(),
                RECIPES_NUMBER);
    }
}
