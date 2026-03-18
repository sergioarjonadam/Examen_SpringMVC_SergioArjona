package org.example.examen_springmvc_sergioarjona.controllers;

import lombok.RequiredArgsConstructor;
import org.example.examen_springmvc_sergioarjona.entities.Item;
import org.example.examen_springmvc_sergioarjona.services.StatsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/stats")
@RequiredArgsConstructor
public class StatsController {

    private final StatsService statsService;

    @GetMapping
    public String showStats(Model model) {
        long totalItems = statsService.getTotalItems();
        List<Item> lowStockItems = statsService.getLowStockItems();
        List<String> manufacturers = statsService.getManufacturers();

        model.addAttribute("totalItems", totalItems);
        model.addAttribute("lowStockItems", lowStockItems);
        model.addAttribute("manufacturers", manufacturers);
        model.addAttribute("stockLimit", StatsService.STOCK_LIMIT);

        return "stats/panel";
    }
}

