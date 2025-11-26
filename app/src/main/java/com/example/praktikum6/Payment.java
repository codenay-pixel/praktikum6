package com.example.praktikum6;

// package com.example.unifiedapp;
public class Payment {
    private int id;
    private String username;
    private String product;
    private double amount;
    private String method;
    private String date;

    public Payment(int id, String username, String product, double amount, String method, String date) {
        this.id = id;
        this.username = username;
        this.product = product;
        this.amount = amount;
        this.method = method;
        this.date = date;
    }

    // getters
    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getProduct() { return product; }
    public double getAmount() { return amount; }
    public String getMethod() { return method; }
    public String getDate() { return date; }

    @Override
    public String toString() {
        return date + " | " + username + " | " + product + " | Rp " + amount + " | " + method;
    }
}
