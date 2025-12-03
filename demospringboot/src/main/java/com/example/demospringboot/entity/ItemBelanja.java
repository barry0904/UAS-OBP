package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
public class ItemBelanja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // relasi ke Produk (Makanan / Minuman)
    @ManyToOne
    private Produk produk;

    private int jumlah;

    public ItemBelanja() {}

    public ItemBelanja(Produk produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
    }

    public double getTotal() {
        return produk.getHarga() * jumlah;
    }

    public Long getId() {
        return id;
    }

    public Produk getProduk() {
        return produk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setProduk(Produk produk) {
        this.produk = produk;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
}
