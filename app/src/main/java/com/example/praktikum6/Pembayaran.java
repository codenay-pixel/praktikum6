package com.example.praktikum6;

public abstract class Pembayaran {
    protected double jumlah;

    public Pembayaran(double jumlah) {
        this.jumlah = jumlah;
    }

    public abstract String prosesBayar();

    public String prosesBayar(double potongan) {
        double total = jumlah - potongan;
        return "Total bayar setelah potongan: Rp " + total;
    }
}

