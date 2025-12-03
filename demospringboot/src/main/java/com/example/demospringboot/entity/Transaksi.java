package com.example.demospringboot.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Transaksi implements Cetak {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(cascade = CascadeType.ALL)
    private List<ItemBelanja> daftarBelanja = new ArrayList<>();

    public void tambahItem(Produk p, int j) {
        daftarBelanja.add(new ItemBelanja(p, j));
    }

    public void tambahItem(Produk p) {
        daftarBelanja.add(new ItemBelanja(p, 1));
    }

    public void kurangiItem(Produk p, int j) {
    for (int i = 0; i < daftarBelanja.size(); i++) {
        ItemBelanja item = daftarBelanja.get(i);

        if (item.getProduk().getId().equals(p.getId())) {
            int baru = item.getJumlah() - j;

            if (baru <= 0) {
                daftarBelanja.remove(i); // hapus item dari transaksi
            } else {
                item.setJumlah(baru); // update jumlah
            }
            return;
        }
    }
}


    public double hitungSubtotal() {
        return daftarBelanja.stream()
                .mapToDouble(ItemBelanja::getTotal)
                .sum();
    }


    public double hitungDiskon(double subtotal) {

        int totalItem = daftarBelanja.stream()
                .mapToInt(ItemBelanja::getJumlah)
                .sum();

        double diskonPersen = (totalItem / 10) * 0.05;

        if (diskonPersen > 0.10) {
            diskonPersen = 0.10;
        }

        return subtotal * diskonPersen;
    }

    public double hitungPajak(double setelahDiskon) {
        return setelahDiskon * 0.10;
    }

    public double hitungTotal() {
        double subtotal = hitungSubtotal();
        double diskon = hitungDiskon(subtotal);
        double setelahDiskon = subtotal - diskon;
        double pajak = hitungPajak(setelahDiskon);
        return setelahDiskon + pajak;
    }

    @Override
    public void cetakStruk() {
        System.out.println("===== STRUK PEMBAYARAN =====");
        daftarBelanja.forEach(item -> {
            System.out.println(item.getProduk().getNama() + " x" + item.getJumlah()
                    + " = " + item.getTotal());
        });

        double subtotal = hitungSubtotal();
        double diskon = hitungDiskon(subtotal);
        double setelahDiskon = subtotal - diskon;
        double pajak = hitungPajak(setelahDiskon);
        double total = hitungTotal();

        System.out.println("-----------------------------");
        System.out.println("Subtotal : " + subtotal);
        System.out.println("Diskon   : " + diskon);
        System.out.println("Pajak    : " + pajak);
        System.out.println("TOTAL    : " + total);
    }

    public Long getId() {
        return id;
    }

    public List<ItemBelanja> getDaftarBelanja() {
        return daftarBelanja;
    }
}
