package com.recipeWebsite.RecipeWebsite.recipe.diet;

import lombok.*;

import javax.persistence.*;

import static javax.persistence.GenerationType.IDENTITY;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "diets")
@Entity
public class Diet {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;
    private String name;

    public Diet(String name) {
        this.name = name;
    }
}
