package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Makanan;
import com.example.demospringboot.service.MakananService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/makanan")
public class MakananController {

    private final MakananService service;

    public MakananController(MakananService service) {
        this.service = service;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("makanan", new Makanan());
        model.addAttribute("listMakanan", service.getAll());
        return "makanan";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("makanan") Makanan makanan) {
        service.save(makanan);
        return "redirect:/makanan";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("makanan", service.getById(id));
        model.addAttribute("listMakanan", service.getAll());
        return "makanan";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/makanan";
    }
}
