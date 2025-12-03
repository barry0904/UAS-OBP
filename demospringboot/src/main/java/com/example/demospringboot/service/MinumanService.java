package com.example.demospringboot.service;

import com.example.demospringboot.entity.Minuman;
import com.example.demospringboot.repository.MinumanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MinumanService {

    private final MinumanRepository repository;

    public MinumanService(MinumanRepository repository) {
        this.repository = repository;
    }

    public List<Minuman> getAll() {
        return repository.findAll();
    }

    public Minuman save(Minuman m) {
        return repository.save(m);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public Minuman getById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
