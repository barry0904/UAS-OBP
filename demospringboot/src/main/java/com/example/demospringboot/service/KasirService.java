package com.example.demospringboot.service;

import com.example.demospringboot.entity.Kasir;
import com.example.demospringboot.repository.KasirRepository;
import org.springframework.stereotype.Service;

@Service
public class KasirService {

    private final KasirRepository repo;

    public KasirService(KasirRepository repo) {
        this.repo = repo;
    }

    public boolean login(String u, String p) {
        Kasir k = repo.findByUsername(u);
        if (k == null) return false;
        return k.getPassword().equals(p);
    }

    public Kasir getKasir(String username) {
        return repo.findByUsername(username);
    }
}
