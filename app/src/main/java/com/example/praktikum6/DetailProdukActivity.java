package com.example.praktikum6;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;


public class DetailProdukActivity extends AppCompatActivity {

    TextView tvProduk, tvHasil;
    Button btnTunai, btnKartu, btnEwallet, btnHistory;
    AppDatabase db;
    String username, namaProduk;
    double hargaProduk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_produk); // Pastikan nama layout BENAR

        // ==============================
        // 1. INISIALISASI DATABASE
        // ==============================
        db = new AppDatabase(this);

        // ==============================
        // 2. AMBIL ID DARI LAYOUT
        // ==============================
        tvProduk   = findViewById(R.id.tvProduk);
        tvHasil    = findViewById(R.id.tvHasil);
        btnTunai   = findViewById(R.id.btnTunai);
        btnKartu   = findViewById(R.id.btnKartu);
        btnEwallet = findViewById(R.id.btnEwallet);
        btnHistory = findViewById(R.id.btnHistory);

        // CEK NULL (debug)
        if (btnTunai == null) {
            Toast.makeText(this, "ERROR: Layout activity_detail_produk SALAH!", Toast.LENGTH_LONG).show();
            return;
        }

        // ==============================
        // 3. AMBIL DATA DARI INTENT
        // ==============================
        username = getIntent().getStringExtra("username");
        String dataProduk = getIntent().getStringExtra("produk");

        String[] split = dataProduk.split(" - ");
        namaProduk = split[0];
        hargaProduk = Double.parseDouble(split[1]);

        tvProduk.setText("Produk: " + namaProduk + "\nHarga: Rp " + hargaProduk);

        // ==============================
        // 4. PEMBAYARAN TUNAI
        // ==============================
        btnTunai.setOnClickListener(v -> {
            tvHasil.setText("Pembayaran tunai berhasil: Rp " + hargaProduk);

            db.insertRiwayat(
                    username,
                    namaProduk,
                    "Tunai",
                    hargaProduk,
                    String.valueOf(System.currentTimeMillis())
            );
        });

        // ==============================
        // 5. PEMBAYARAN KARTU
        // ==============================
        btnKartu.setOnClickListener(v -> {
            tvHasil.setText("Pembayaran kartu berhasil: Rp " + hargaProduk);

            db.insertRiwayat(
                    username,
                    namaProduk,
                    "Kartu",
                    hargaProduk,
                    String.valueOf(System.currentTimeMillis())
            );
        });

        // ==============================
        // 6. PEMBAYARAN E-WALLET
        // ==============================
        btnEwallet.setOnClickListener(v -> {
            tvHasil.setText("Pembayaran e-wallet berhasil: Rp " + hargaProduk);

            db.insertRiwayat(
                    username,
                    namaProduk,
                    "E-Wallet",
                    hargaProduk,
                    String.valueOf(System.currentTimeMillis())
            );
        });

        // ==============================
        // 7. BUTTON RIWAYAT
        // ==============================
        btnHistory.setOnClickListener(v -> {
            startActivity(new Intent(this, RiwayatActivity.class)
                    .putExtra("username", username));
        });
    }
}
