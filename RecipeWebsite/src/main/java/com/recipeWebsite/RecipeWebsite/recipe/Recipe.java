package com.recipeWebsite.RecipeWebsite.recipe;

import com.recipeWebsite.RecipeWebsite.recipe.cuisine.Cuisine;
import com.recipeWebsite.RecipeWebsite.recipe.diet.Diet;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Set;

import static javax.persistence.CascadeType.ALL;
import static javax.persistence.FetchType.LAZY;
import static javax.persistence.GenerationType.IDENTITY;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "recipes")
@Entity
public class Recipe {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    public Long id;
    @NotEmpty
    private String foodName;
    @NotNull
    private Integer timeToPrepare;
    private boolean vegan;
    private boolean vegetarian;
    @Lob
    @Basic(fetch = LAZY)
    private byte[] image;
    private String imageType;
    @ManyToMany
    @JoinTable(name = "recipes_cuisines")
    private Set<Cuisine> cuisine;
    @NotEmpty
    @Column(columnDefinition = "text")
    private String instructions;
    @NotEmpty
    @Column(columnDefinition = "text")
    private String summary;
    @ManyToMany(cascade = ALL)
    @JoinTable(name = "recipes_ingredients")
    private Set<Ingredient> ingredients;
    @CreationTimestamp
    private LocalDateTime createdOn;
    @UpdateTimestamp
    private LocalDateTime updatedOn;

}
