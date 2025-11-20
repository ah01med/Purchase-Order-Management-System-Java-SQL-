/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main;

// ✅ Add this import
import com.utils.FileHandler;

import java.util.*;

public class Login {

    public static Map<String, String> authenticate(String inputUsername, String inputPassword) {
        List<String> lines = FileHandler.readFile("src/resources/users.txt");

        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length == 4) {
                String userId = parts[0];
                String username = parts[1];
                String password = parts[2];
                String role = parts[3];

                if (username.equals(inputUsername) && password.equals(inputPassword)) {
                    Map<String, String> userInfo = new HashMap<>();
                    userInfo.put("userId", userId);
                    userInfo.put("username", username);
                    userInfo.put("role", role);
                    return userInfo;
                }
            }
        }

        return null;
    }
}
