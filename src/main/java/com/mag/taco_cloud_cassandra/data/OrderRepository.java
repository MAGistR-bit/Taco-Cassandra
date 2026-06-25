package com.mag.taco_cloud_cassandra.data;

import com.mag.taco_cloud_cassandra.domain.TacoOrder;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface OrderRepository
        extends CrudRepository<TacoOrder, UUID> {
}
