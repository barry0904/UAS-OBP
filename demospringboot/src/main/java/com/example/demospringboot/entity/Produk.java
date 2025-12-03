package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Produk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String kode;
    private String nama;
    private double harga;

    public Produk() {}

    public Produk(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    public Long getId() { return id; }
    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    public abstract String getKategori();

    @Override
    public String toString() {
        return kode + " - " + nama + " (" + getKategori() + ")";
    }
}
