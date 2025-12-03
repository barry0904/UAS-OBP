package com.example.demospringboot.service;

import com.example.demospringboot.entity.Makanan;
import com.example.demospringboot.repository.MakananRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MakananService {

    private final MakananRepository repository;

    public MakananService(MakananRepository repository) {
        this.repository = repository;
    }

    public List<Makanan> getAll() {
        return repository.findAll();
    }

    public Makanan save(Makanan m) {
        return repository.save(m);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public Makanan getById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
