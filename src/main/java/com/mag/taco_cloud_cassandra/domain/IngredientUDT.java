package com.mag.taco_cloud_cassandra.domain;

import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.cassandra.core.mapping.UserDefinedType;

/**
 * @author Mikhail
 * <p>Класс, определяемый пользователем (для хранения ингредиентов)</p>
 */
@Data
@RequiredArgsConstructor
@NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
@UserDefinedType("ingredient")
public class IngredientUDT {

    /* Пользовательский тип может включать любые свойства, но от него
    * не требуется обладать свойством, уникально идентифицирующим его экземпляры.*/

    private final String name;
    private final Ingredient.Type type;
}
