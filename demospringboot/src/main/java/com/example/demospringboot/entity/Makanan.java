package com.example.demospringboot.entity;

import jakarta.persistence.Entity;

@Entity
public class Makanan extends Produk {

    public Makanan() {}

    public Makanan(String kode, String nama, double harga) {
        super(kode, nama, harga);
    }

    @Override
    public String getKategori() {
        return "Makanan";
    }
}
