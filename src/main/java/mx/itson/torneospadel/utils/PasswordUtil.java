/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.torneospadel.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/**
 *
 * @author dag13
 */
public class PasswordUtil {
    public static String hash(String password) {

        try {

            MessageDigest md =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash =
                    md.digest(
                        password.getBytes(
                            StandardCharsets.UTF_8
                        )
                    );

            StringBuilder sb =
                    new StringBuilder();

            for(byte b : hash){
                sb.append(
                    String.format("%02x", b)
                );
            }

            return sb.toString();

        } catch(Exception e) {

            throw new RuntimeException(e);

        }

    }
}
