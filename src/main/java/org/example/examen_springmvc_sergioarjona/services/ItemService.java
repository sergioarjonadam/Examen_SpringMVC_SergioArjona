package org.example.examen_springmvc_sergioarjona.services;

import lombok.RequiredArgsConstructor;
import org.example.examen_springmvc_sergioarjona.entities.Item;
import org.example.examen_springmvc_sergioarjona.repositories.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;

    public List<Item> findAll() {
        return itemRepository.findAll();
    }

    public Optional<Item> findByInternalId(Integer id) {
        return itemRepository.findById(id);
    }

    public Optional<Item> findByEan(String ean) {
        return itemRepository.findByEAN(ean);
    }

    public Item save(Item item) {
        return itemRepository.save(item);
    }

    public List<Item> findLowStock(int stockLimit) {
        return itemRepository.findByCountLessThan(stockLimit);
    }

    public long countAll() {
        return itemRepository.count();
    }

    public List<String> findAllManufacturers() {
        return itemRepository.findByManufacturerNotNull()
                .stream()
                .map(Item::getManufacturer)
                .filter(m -> m != null && !m.isBlank())
                .distinct()
                .sorted(Comparator.naturalOrder())
                .collect(Collectors.toList());
    }
}

