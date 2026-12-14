package com.campus.gearshare.controller;

import com.campus.gearshare.entity.GearItem;
import com.campus.gearshare.service.GearItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Controller
public class GearItemController {

    @Autowired
    private GearItemService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("items", service.findAvailable());
        return "index";
    }

    @GetMapping("/items")
    public String list(@RequestParam(required = false) String keyword, Model model) {
        List<GearItem> items = (keyword == null || keyword.isEmpty())
                ? service.findAll()
                : service.searchByName(keyword);
        model.addAttribute("items", items);
        model.addAttribute("keyword", keyword);
        return "list";
    }

    @GetMapping("/items/add")
    public String addForm(Model model) {
        model.addAttribute("item", new GearItem());
        return "add";
    }

    @PostMapping("/items/add")
    public String addSubmit(@Valid @ModelAttribute("item") GearItem item,
                            BindingResult result) {
        if (result.hasErrors()) {
            return "add";
        }
        service.save(item);
        return "redirect:/items";
    }

    @GetMapping("/items/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        GearItem item = service.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("无效ID: " + id));
        model.addAttribute("item", item);
        return "edit";
    }

    @PostMapping("/items/edit/{id}")
    public String editSubmit(@PathVariable Long id,
                             @Valid @ModelAttribute("item") GearItem item,
                             BindingResult result) {
        if (result.hasErrors()) {
            return "edit";
        }
        item.setId(id);
        service.save(item);
        return "redirect:/items";
    }

    @GetMapping("/items/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/items";
    }

    @GetMapping("/items/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        GearItem item = service.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("无效ID: " + id));
        model.addAttribute("item", item);
        return "view";
    }

    @PostMapping("/items/mark-borrowed/{id}")
    public String markBorrowed(@PathVariable Long id) {
        service.findById(id).ifPresent(item -> {
            item.setStatus("已借出");
            service.save(item);
        });
        return "redirect:/items";
    }

    @PostMapping("/items/mark-available/{id}")
    public String markAvailable(@PathVariable Long id) {
        service.findById(id).ifPresent(item -> {
            item.setStatus("可借用");
            service.save(item);
        });
        return "redirect:/items";
    }
}
