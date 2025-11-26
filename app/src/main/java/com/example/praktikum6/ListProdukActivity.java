package com.example.praktikum6;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.view.View;
import android.content.Intent;

public class ListProdukActivity extends AppCompatActivity {

    ListView listProduk;
    Button btnRiwayat;
    String username = "";

    String[] produk = {
            "Laptop - 7500000",
            "Smartphone - 3500000",
            "Headset - 250000"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_produk);

        username = getIntent().getStringExtra("username");

        listProduk = findViewById(R.id.listProduk);
        btnRiwayat = findViewById(R.id.btnRiwayat);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, produk);
        listProduk.setAdapter(adapter);

        // klik produk → masuk detail
        listProduk.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(ListProdukActivity.this, DetailProdukActivity.class);
            intent.putExtra("produk", produk[position]);
            intent.putExtra("username", username);
            startActivity(intent);
        });

        // tombol lihat riwayat
        btnRiwayat.setOnClickListener(v -> {
            Intent intent = new Intent(ListProdukActivity.this, RiwayatActivity.class);
            intent.putExtra("username", username);
            startActivity(intent);
        });
    }
}
