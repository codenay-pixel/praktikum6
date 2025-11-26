package com.example.praktikum6;

public class BayarKartu extends Pembayaran {

    public BayarKartu(double jumlah) {
        super(jumlah);
    }

    @Override
    public String prosesBayar() {
        return "Pembayaran kartu diproses sejumlah: Rp " + jumlah;
    }
}
