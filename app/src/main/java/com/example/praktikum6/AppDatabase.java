package com.example.praktikum6;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

public class AppDatabase extends SQLiteOpenHelper {

    private static final String DB_NAME = "praktikum6db";
    private static final int DB_VERSION = 1;

    public AppDatabase(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // TABEL USER
        db.execSQL("CREATE TABLE users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT UNIQUE, " +
                "password TEXT)");

        // USER DEFAULT
        db.execSQL("INSERT INTO users (username, password) VALUES ('admin', '1234')");

        // TABEL RIWAYAT PEMBAYARAN
        db.execSQL("CREATE TABLE riwayat (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT, " +
                "produk TEXT, " +
                "jenisPembayaran TEXT, " +
                "harga REAL, " +
                "tanggal TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS riwayat");
        onCreate(db);
    }

    // ---------------------------
    // LOGIN
    // ---------------------------
    public boolean loginUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT * FROM users WHERE username=? AND password=?",
                new String[]{username, password}
        );
        boolean ok = c.moveToFirst();
        c.close();
        return ok;
    }

    // ---------------------------
    // REGISTER
    // ---------------------------
    public boolean registerUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("username", username);
        cv.put("password", password);
        long result = db.insert("users", null, cv);
        return result != -1;
    }

    // ---------------------------
    // INSERT RIWAYAT PEMBAYARAN
    // ---------------------------
    // PARAMETER YANG BENAR = 5
    public boolean insertRiwayat(String username,
                                 String produk,
                                 String jenisPembayaran,
                                 double harga,
                                 String tanggal) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("username", username);
        cv.put("produk", produk);
        cv.put("jenisPembayaran", jenisPembayaran);
        cv.put("harga", harga);
        cv.put("tanggal", tanggal);

        long result = db.insert("riwayat", null, cv);
        return result != -1;
    }

    // ---------------------------
    // GET RIWAYAT
    // ---------------------------
    public Cursor getRiwayat(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM riwayat WHERE username=? ORDER BY id DESC",
                new String[]{username}
        );
    }
}
