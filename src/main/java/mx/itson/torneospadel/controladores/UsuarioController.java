/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.torneospadel.controladores;

import mx.itson.torneospadel.entidades.Usuario;
import mx.itson.torneospadel.modelos.UsuarioModel;
import mx.itson.torneospadel.utils.PasswordUtil;

/**
 *
 * @author dag13
 */
public class UsuarioController {
    
    private UsuarioModel modelo;

    //Inyectar modelo
    public UsuarioController(UsuarioModel modelo) {
        this.modelo = modelo;
    }
    
    public Usuario login(
            String nombre,
            String passwordPlano
    ) {

        String hash =
            PasswordUtil.hash(passwordPlano);

        return modelo.login(
            nombre,
            hash
        );
    }
    
    public boolean registrar(
            String nombre,
            String passwordPlano
    ) {

        String hash =
                PasswordUtil.hash(
                        passwordPlano
                );

        Usuario usuario =
                new Usuario(
                        nombre,
                        hash,
                        "operador"
                );

        return modelo.crear(usuario);

    }
}
