package com.recipeWebsite.RecipeWebsite.recipe;

import com.recipeWebsite.RecipeWebsite.recipe.cuisine.Cuisine;
import com.recipeWebsite.RecipeWebsite.recipe.ingredient.Ingredient;
import com.recipeWebsite.RecipeWebsite.recipe.rating.Rating;
import com.recipeWebsite.RecipeWebsite.user.User;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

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
    @ManyToOne
    @JoinColumn(name = "cuisine_id")
    private Cuisine cuisine;
    @NotEmpty
    @Column(columnDefinition = "text")
    private String instructions;
    @NotEmpty
    @Column(columnDefinition = "text")
    private String summary;
    @ManyToMany(cascade = ALL)
    @JoinTable(name = "recipes_ingredients")
    private List<Ingredient> ingredients;
    @OneToMany(mappedBy = "recipe")
    private List<Rating> ratings;
    @CreationTimestamp
    private LocalDateTime createdOn;
    @UpdateTimestamp
    private LocalDateTime updatedOn;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User createdBy;
}
