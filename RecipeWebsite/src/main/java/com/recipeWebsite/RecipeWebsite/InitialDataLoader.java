package com.recipeWebsite.RecipeWebsite;

import com.recipeWebsite.RecipeWebsite.recipe.save.RecipeSaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class InitialDataLoader {

    // number of the recipes which will be retrieved from the api for each food type
    private static final Integer RECIPES_NUMBER = 10;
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

    private static final Set<String> UNITS = Set.of(
            "drop",
            "smidgen",
            "pinch",
            "dash",
            "fluid dram",
            "tablespoon",
            "gill",
            "cup",
            "pint",
            "quart",
            "gallon",
            "piece",
            "slice",
            "fruit",
            "g",
            "ml",
            "oz",
            "serving"
    );

    private static final Set<String> RECIPES_TO_RETRIEVE = Set.of(
//            "pizza",
            "burger"
//            "sushi",
//            "kebab",
//            "pasta",
//            "chicken"
    );

    private final RecipeSaveService recipeSaveService;

    @EventListener(ApplicationReadyEvent.class)
    public void loadDataIntoDatabase() {
        // check whether flag is enabled and then initialize
        // otherwise do nothing
        recipeSaveService.saveInitialData(
                CUISINES,
                RECIPES_TO_RETRIEVE,
                UNITS,
                RECIPES_NUMBER);
    }
}
