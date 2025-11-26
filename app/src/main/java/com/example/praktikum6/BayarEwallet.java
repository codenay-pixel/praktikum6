package com.example.praktikum6;

public class BayarEwallet extends Pembayaran {

    public BayarEwallet(double jumlah) {
        super(jumlah);
    }

    @Override
    public String prosesBayar() {
        return "Pembayaran E-Wallet sukses sejumlah: Rp " + jumlah;
    }
}
