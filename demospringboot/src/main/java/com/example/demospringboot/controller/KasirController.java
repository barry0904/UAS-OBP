package com.example.demospringboot.controller;

import com.example.demospringboot.service.KasirService;
import com.example.demospringboot.entity.Kasir;
import com.example.demospringboot.repository.KasirRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class KasirController {

    private final KasirService kasirService;
    private final KasirRepository repo;

    public KasirController(KasirService kasirService, KasirRepository repo) {
        this.kasirService = kasirService;
        this.repo = repo;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        if (kasirService.login(username, password)) {
            Kasir k = repo.findByUsername(username);
            session.setAttribute("kasir", k);
            return "redirect:/transaksi";
        }

        model.addAttribute("error", "Username atau password salah!");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
