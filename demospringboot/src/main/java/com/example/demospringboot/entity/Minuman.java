package com.example.demospringboot.entity;

import jakarta.persistence.Entity;

@Entity
public class Minuman extends Produk {

    public Minuman() {}

    public Minuman(String kode, String nama, double harga) {
        super(kode, nama, harga);
    }

    @Override
    public String getKategori() {
        return "Minuman";
    }
}
