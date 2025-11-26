package com.example.praktikum6;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {
    EditText edtUser, edtPass;
    Button btnLogin, btnRegister;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // lihat layout contoh di bawah

        db = new AppDatabase(this);
        edtUser = findViewById(R.id.edtUsername);
        edtPass = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        btnLogin.setOnClickListener(v -> {
            String user = edtUser.getText().toString().trim();
            String pass = edtPass.getText().toString().trim();
            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Isi username & password", Toast.LENGTH_SHORT).show();
                return;
            }

            if (db.loginUser(user, pass)) {
                // kalau admin, buka AdminActivity (opsional)
                if (user.equals("admin")) {
                    startActivity(new Intent(this, AdminActivity.class));
                } else {
                    Intent i = new Intent(this, ListProdukActivity.class);
                    i.putExtra("username", user);
                    startActivity(i);
                }
                finish();
            } else {
                Toast.makeText(this, "Login gagal!", Toast.LENGTH_SHORT).show();
            }
        });

        btnRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
    }

}
