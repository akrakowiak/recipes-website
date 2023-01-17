package com.recipeWebsite.RecipeWebsite.recipe.rating;

import com.recipeWebsite.RecipeWebsite.recipe.Recipe;
import com.recipeWebsite.RecipeWebsite.user.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import static javax.persistence.GenerationType.IDENTITY;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "ratings")
@Entity
public class Rating {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    @Min(1) @Max(5)
    private Integer ratingValue;

    @NotBlank(message = "Description must not be empty")
    private String description;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "recipe_id")
    private Recipe recipe;
}
