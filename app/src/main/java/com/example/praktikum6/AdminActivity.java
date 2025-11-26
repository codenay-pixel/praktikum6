package com.example.praktikum6;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;

import java.util.List;

public class AdminActivity extends AppCompatActivity {
    ListView listView;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        dbHelper = new DatabaseHelper(this);
        listView = findViewById(R.id.listUser);

        List<String> users = dbHelper.getAllUsers();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, users);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            String selected = users.get(position);
            if (dbHelper.deleteUser(selected)) {
                Toast.makeText(this, "User " + selected + " dihapus!", Toast.LENGTH_SHORT).show();
                users.remove(position);
                adapter.notifyDataSetChanged();
            }
        });
    }
}
