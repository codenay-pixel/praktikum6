package com.example.praktikum6;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class PaymentHistoryActivity extends AppCompatActivity {

    ListView listHistory;
    AppDatabase db;
    String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_history);

        db = new AppDatabase(this);
        listHistory = findViewById(R.id.listHistory);

        // Username dikirim dari ListProdukActivity atau MainActivity
        username = getIntent().getStringExtra("username");

        loadHistory();
    }

    private void loadHistory() {
        Cursor c = db.getRiwayat(username);
        ArrayList<String> data = new ArrayList<>();

        while (c.moveToNext()) {
            String produk = c.getString(c.getColumnIndex("produk"));
            String jenis = c.getString(c.getColumnIndex("jenisPembayaran"));
            double harga = c.getDouble(c.getColumnIndex("harga"));
            String tanggal = c.getString(c.getColumnIndex("tanggal"));

            data.add(
                    "Produk: " + produk +
                            "\nJenis: " + jenis +
                            "\nHarga: Rp " + harga +
                            "\nTanggal: " + tanggal
            );
        }
        c.close();

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, data);

        listHistory.setAdapter(adapter);
    }
}
