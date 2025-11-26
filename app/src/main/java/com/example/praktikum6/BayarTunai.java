package com.example.praktikum6;

public class BayarTunai extends Pembayaran {

    public BayarTunai(double jumlah) {
        super(jumlah);
    }

    @Override
    public String prosesBayar() {
        return "Pembayaran tunai diterima sejumlah: Rp " + jumlah;
    }
}
