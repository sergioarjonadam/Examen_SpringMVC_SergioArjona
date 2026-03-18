package org.example.examen_springmvc_sergioarjona.services;

import lombok.RequiredArgsConstructor;
import org.example.examen_springmvc_sergioarjona.entities.Item;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StatsService {

    public static final int STOCK_LIMIT = 100;

    private final ItemService itemService;

    public long getTotalItems() {
        return itemService.countAll();
    }

    public List<Item> getLowStockItems() {
        return itemService.findLowStock(STOCK_LIMIT);
    }

    public List<String> getManufacturers() {
        return itemService.findAllManufacturers();
    }
}

