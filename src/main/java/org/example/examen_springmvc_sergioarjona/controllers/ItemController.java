package org.example.examen_springmvc_sergioarjona.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.examen_springmvc_sergioarjona.entities.Item;
import org.example.examen_springmvc_sergioarjona.services.ItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @GetMapping
    public String listItems(Model model) {
        List<Item> items = itemService.findAll()
                .stream()
                .sorted(Comparator.comparing(Item::getTitle, String.CASE_INSENSITIVE_ORDER))
                .toList();
        model.addAttribute("items", items);
        return "items/list";
    }

    @GetMapping("/{id}")
    public String getItemById(@PathVariable Integer id, Model model) {
        Item item = itemService.findByInternalId(id)
                .orElseThrow(() -> new IllegalArgumentException("Item no encontrado con id " + id));
        model.addAttribute("item", item);
        return "items/detail";
    }

    @GetMapping("/ean/{ean}")
    public String getItemByEan(@PathVariable String ean, Model model) {
        Item item = itemService.findByEan(ean)
                .orElseThrow(() -> new IllegalArgumentException("Item no encontrado con EAN " + ean));
        model.addAttribute("item", item);
        return "items/detail";
    }

    @GetMapping("/{id}/edit")
    public String editItemForm(@PathVariable Integer id, Model model) {
        Item item = itemService.findByInternalId(id)
                .orElseThrow(() -> new IllegalArgumentException("Item no encontrado con id " + id));
        model.addAttribute("item", item);
        model.addAttribute("categories", extractCategories());
        return "items/edit";
    }

    @PostMapping("/{id}/edit")
    public String updateItem(@PathVariable Integer id,
                             @Valid @ModelAttribute("item") Item item,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", extractCategories());
            return "items/edit";
        }
        itemService.save(item);
        return "redirect:/items/" + id;
    }

    private List<String> extractCategories() {
        return itemService.findAll().stream()
                .map(Item::getCategory)
                .filter(c -> c != null && !c.isBlank())
                .distinct()
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .toList();
    }
}

