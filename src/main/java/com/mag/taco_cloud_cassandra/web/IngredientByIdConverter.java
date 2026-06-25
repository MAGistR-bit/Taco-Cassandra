package com.mag.taco_cloud_cassandra.web;

import com.mag.taco_cloud_cassandra.data.IngredientRepository;
import com.mag.taco_cloud_cassandra.domain.Ingredient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class IngredientByIdConverter implements Converter<String, Ingredient> {

    private final IngredientRepository ingredientRepo;

    @Autowired
    public IngredientByIdConverter(IngredientRepository ingredientRepo) {
        this.ingredientRepo = ingredientRepo;
    }

    /**
     * Конвертирует строку в {@link Ingredient}
     * @param id идентификатор ингредиента (например, "FLTO")
     * @return объект {@link Ingredient}
     */
    @Override
    public Ingredient convert(String id) {
        return ingredientRepo.findById(id).orElse(null);
    }
}
