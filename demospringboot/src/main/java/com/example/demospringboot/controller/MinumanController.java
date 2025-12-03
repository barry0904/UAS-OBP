package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Minuman;
import com.example.demospringboot.service.MinumanService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/minuman")
public class MinumanController {

    private final MinumanService service;

    public MinumanController(MinumanService service) {
        this.service = service;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("minuman", new Minuman());
        model.addAttribute("listMinuman", service.getAll());
        return "minuman";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("minuman") Minuman minuman) {
        service.save(minuman);
        return "redirect:/minuman";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("minuman", service.getById(id));
        model.addAttribute("listMinuman", service.getAll());
        return "minuman";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/minuman";
    }
}
