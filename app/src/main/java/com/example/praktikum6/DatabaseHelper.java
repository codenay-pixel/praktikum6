package com.example.praktikum6;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper implements UserDAO {

    private static final String DB_NAME = "userdb";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT UNIQUE, password TEXT, role TEXT)");
        db.execSQL("INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin')");
        db.execSQL("CREATE TABLE riwayat (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "produk TEXT, " +
                "metode TEXT, " +
                "jumlah REAL, " +
                "tanggal TEXT)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        onCreate(db);
    }

    @Override
    public boolean registerUser(String username, String password, String role) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("username", username);
        cv.put("password", password);
        cv.put("role", role);
        long result = db.insert("users", null, cv);
        return result != -1;
    }

    @Override
    public boolean loginUser(String username, String password) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM users WHERE username=? AND password=?", new String[]{username, password});
        boolean success = c.moveToFirst();
        c.close();
        return success;
    }

    @Override
    public boolean updatePassword(String username, String newPassword) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("password", newPassword);
        int result = db.update("users", cv, "username=?", new String[]{username});
        return result > 0;
    }

    @Override
    public boolean deleteUser(String username) {
        SQLiteDatabase db = getWritableDatabase();
        int result = db.delete("users", "username=?", new String[]{username});
        return result > 0;
    }

    @Override
    public List<String> getAllUsers() {
        List<String> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT username FROM users WHERE role='user'", null);
        while (c.moveToNext()) {
            list.add(c.getString(0));
        }
        c.close();
        return list;
    }
    public void insertRiwayat(String produk, String metode, double jumlah, String tanggal) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("produk", produk);
        cv.put("metode", metode);
        cv.put("jumlah", jumlah);
        cv.put("tanggal", tanggal);
        db.insert("riwayat", null, cv);
    }

    public List<String> getAllRiwayat() {
        List<String> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM riwayat ORDER BY id DESC", null);

        while (c.moveToNext()) {
            String data = "Produk: " + c.getString(1) +
                    "\nMetode: " + c.getString(2) +
                    "\nJumlah: Rp " + c.getDouble(3) +
                    "\nTanggal: " + c.getString(4);
            list.add(data);
        }
        c.close();
        return list;
    }

}
