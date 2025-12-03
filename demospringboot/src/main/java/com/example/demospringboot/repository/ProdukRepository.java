package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Produk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdukRepository extends JpaRepository<Produk, Long> {
}

