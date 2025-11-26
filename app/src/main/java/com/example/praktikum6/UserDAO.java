package com.example.praktikum6;


import java.util.List;

public interface UserDAO {
    boolean registerUser(String username, String password, String role);
    boolean loginUser(String username, String password);
    boolean updatePassword(String username, String newPassword);
    boolean deleteUser(String username);
    List<String> getAllUsers();
}
