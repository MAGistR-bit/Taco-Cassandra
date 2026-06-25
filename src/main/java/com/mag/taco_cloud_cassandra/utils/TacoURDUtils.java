package com.mag.taco_cloud_cassandra.utils;

import com.mag.taco_cloud_cassandra.domain.Ingredient;
import com.mag.taco_cloud_cassandra.domain.IngredientUDT;
import com.mag.taco_cloud_cassandra.domain.Taco;
import com.mag.taco_cloud_cassandra.domain.TacoUDT;

import java.util.List;
import java.util.stream.Collectors;

public class TacoURDUtils {

    public static IngredientUDT toIngredientUDT(Ingredient ingredient) {
        return new IngredientUDT(ingredient.getName(), ingredient.getType());
    }

    public static TacoUDT toTacoUDT(Taco taco) {
        return new TacoUDT(taco.getName(), taco.getIngredients());
    }

    public static List<IngredientUDT> toIngredientUDTs(List<Ingredient> ingredients) {
        return ingredients.stream()
                .map(TacoURDUtils::toIngredientUDT)
                .collect(Collectors.toList());
    }
}
