package com.recipeWebsite.RecipeWebsite.recipe.rating;

import com.recipeWebsite.RecipeWebsite.user.User;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import static javax.persistence.GenerationType.IDENTITY;

@Data
@NoArgsConstructor
@Table(name = "ratings")
@Entity
public class Rating {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;
    @Min(1) @Max(5)
    private Integer value;
    @NotNull
    private User user;

}
