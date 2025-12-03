package com.example.demospringboot.service;

import com.example.demospringboot.entity.Transaksi;
import com.example.demospringboot.repository.TransaksiRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TransaksiService {

    private final TransaksiRepository repo;

    public TransaksiService(TransaksiRepository repo) {
        this.repo = repo;
    }

    public List<Transaksi> getAll() {
        return repo.findAll();
    }

    public Transaksi save(Transaksi t) {
        return repo.save(t);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Transaksi getById(Long id) {
        return repo.findById(id).orElse(null);
    }
}
