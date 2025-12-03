package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Kasir;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KasirRepository extends JpaRepository<Kasir, Long> {
    Kasir findByUsername(String username);
}
