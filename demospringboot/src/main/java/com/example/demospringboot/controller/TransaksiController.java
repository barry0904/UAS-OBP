package com.example.demospringboot.controller;

import com.example.demospringboot.entity.*;
import com.example.demospringboot.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/transaksi")
public class TransaksiController {

    private final TransaksiService transaksiService;
    private final ProdukService produkService;

    public TransaksiController(TransaksiService transaksiService, ProdukService produkService) {
        this.transaksiService = transaksiService;
        this.produkService = produkService;
    }

    @GetMapping
    public String index(Model model, HttpSession session) {

        Kasir kasir = (Kasir) session.getAttribute("kasir");
        if (kasir == null) return "redirect:/login";

        model.addAttribute("kasir", kasir);


        Transaksi transaksi = (Transaksi) session.getAttribute("transaksiAktif");
        if (transaksi == null) {
            transaksi = new Transaksi();
            session.setAttribute("transaksiAktif", transaksi);
        }

        model.addAttribute("daftarBelanja", transaksi.getDaftarBelanja());
        model.addAttribute("subtotal", transaksi.hitungSubtotal());
        model.addAttribute("diskon", transaksi.hitungDiskon(transaksi.hitungSubtotal()));
        model.addAttribute("pajak", transaksi.hitungPajak(
                transaksi.hitungSubtotal() - transaksi.hitungDiskon(transaksi.hitungSubtotal())
        ));
        model.addAttribute("total", transaksi.hitungTotal());

        model.addAttribute("produkList", produkService.getAllProduk());

        return "transaksi";
    }

    @PostMapping("/add")
    public String addItem(HttpSession session,
                          @RequestParam Long produkId,
                          @RequestParam(defaultValue = "1") int jumlah) {

        Produk produk = produkService.getById(produkId);

        Transaksi transaksi = (Transaksi) session.getAttribute("transaksiAktif");
        if (transaksi == null) transaksi = new Transaksi();

        transaksi.tambahItem(produk, jumlah);

        session.setAttribute("transaksiAktif", transaksi);

        return "redirect:/transaksi";
    }

    @PostMapping("/selesai")
    public String transaksiSelesai(HttpSession session) {

        Transaksi transaksi = (Transaksi) session.getAttribute("transaksiAktif");

        if (transaksi == null || transaksi.getDaftarBelanja().isEmpty()) {
            return "redirect:/transaksi?error=empty";
        }


        transaksiService.save(transaksi);

        Long id = transaksi.getId(); 


        session.removeAttribute("transaksiAktif");

        return "redirect:/transaksi/struk/" + id;
    }

    @GetMapping("/struk/{id}")
    public String cetakStruk(@PathVariable Long id, Model model) {

        Transaksi transaksi = transaksiService.getById(id);
        if (transaksi == null) return "redirect:/transaksi?error=notfound";

        model.addAttribute("struk", transaksi);
        return "struk";
    }


    
}
