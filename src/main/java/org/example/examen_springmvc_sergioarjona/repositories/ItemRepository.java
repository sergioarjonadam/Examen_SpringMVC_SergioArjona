package org.example.examen_springmvc_sergioarjona.repositories;

import org.example.examen_springmvc_sergioarjona.entities.Item;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface ItemRepository extends MongoRepository<Item, String> {

    Optional<Item> findById(Integer id);

    Optional<Item> findByEAN(String EAN);

    List<Item> findByCountLessThan(Integer stockLimit);

    List<Item> findByManufacturerNotNull();
}

