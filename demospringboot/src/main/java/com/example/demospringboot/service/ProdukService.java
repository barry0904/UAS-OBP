package com.example.demospringboot.service;

import com.example.demospringboot.repository.ProdukRepository;
import com.example.demospringboot.entity.Produk;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdukService {

    private final ProdukRepository repository;

    public ProdukService(ProdukRepository repository) {
        this.repository = repository;
    }

    public List<Produk> getAllProduk() {
        return repository.findAll();
    }

    public Produk getById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
