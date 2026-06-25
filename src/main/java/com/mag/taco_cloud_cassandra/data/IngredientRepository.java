package com.mag.taco_cloud_cassandra.data;

import com.mag.taco_cloud_cassandra.domain.Ingredient;
import org.springframework.data.repository.CrudRepository;

public interface IngredientRepository
        extends CrudRepository<Ingredient, String> {
}
