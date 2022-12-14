package com.recipeWebsite.RecipeWebsite.recipe.ingredient;

import com.recipeWebsite.RecipeWebsite.recipe.unit.Unit;
import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import static javax.persistence.GenerationType.IDENTITY;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "ingredients")
@Entity
public class Ingredient {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;
    @NotEmpty
    private String name;
    @NotNull
    private Double amount;
    @ManyToOne
    private Unit unit;
}

