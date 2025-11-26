package com.example.praktikum6;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.database.Cursor;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class RiwayatActivity extends AppCompatActivity {

    ListView listView;
    AppDatabase db;
    String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riwayat);

        listView = findViewById(R.id.listRiwayat);
        db = new AppDatabase(this);

        username = getIntent().getStringExtra("username");

        loadData();
    }

    private void loadData() {
        Cursor cursor = db.getRiwayat(username);

        ArrayList<String> list = new ArrayList<>();

        while (cursor.moveToNext()) {
            String produk = cursor.getString(cursor.getColumnIndexOrThrow("produk"));
            String jenis = cursor.getString(cursor.getColumnIndexOrThrow("jenisPembayaran"));
            double harga = cursor.getDouble(cursor.getColumnIndexOrThrow("harga"));
            String tanggal = cursor.getString(cursor.getColumnIndexOrThrow("tanggal"));

            list.add(
                    "Produk: " + produk +
                            "\nPembayaran: " + jenis +
                            "\nHarga: Rp " + harga +
                            "\nTanggal: " + tanggal
            );
        }

        cursor.close();

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, list);

        listView.setAdapter(adapter);
    }
}
