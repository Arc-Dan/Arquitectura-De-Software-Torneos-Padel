/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.torneospadel.seguridad;

import mx.itson.torneospadel.entidades.Usuario;

/**
 *
 * @author dag13
 */
public class Session {
    private static Usuario usuarioActual;

    /**
     * Inicia sesión.
     */
    public static void login(Usuario usuario) {
        usuarioActual = usuario;
    }

    /**
     * Cierra sesión.
     */
    public static void logout() {
        usuarioActual = null;
    }

    /**
     * Devuelve el usuario autenticado.
     */
    public static Usuario getUsuarioActual() {
        return usuarioActual;
    }

    /**
     * Indica si hay una sesión activa.
     */
    public static boolean isLoggedIn() {
        return usuarioActual != null;
    }

    /**
     * Verifica si el usuario actual es administrador.
     */
    public static boolean esAdmin() {

        if(usuarioActual == null) {
            return false;
        }

        return "admin".equalsIgnoreCase(
                usuarioActual.getRol()
        );
    }

    /**
     * Verifica si el usuario actual es operador.
     */
    public static boolean esOperador() {

        if(usuarioActual == null) {
            return false;
        }

        return "operador".equalsIgnoreCase(
                usuarioActual.getRol()
        );
    }
}
