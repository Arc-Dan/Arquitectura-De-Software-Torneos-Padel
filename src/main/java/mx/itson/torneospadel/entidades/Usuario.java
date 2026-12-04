/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.torneospadel.entidades;

/**
 *
 * @author dag13
 */
public class Usuario {
    private int id;
    private String nombre;
    private String contraseniaHash;
    private String rol;

    public Usuario(int id, String nombre, String contraseniaHash, String rol) {
        this.id = id;
        this.nombre = nombre;
        this.contraseniaHash = contraseniaHash;
        this.rol = rol;
    }

    public Usuario(String nombre, String contraseniaHash) {
        this.nombre = nombre;
        this.contraseniaHash = contraseniaHash;
    }

    public Usuario(String nombre, String contraseniaHash, String rol) {
        this.nombre = nombre;
        this.contraseniaHash = contraseniaHash;
        this.rol = rol;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContraseniaHash() {
        return contraseniaHash;
    }

    public void setContraseniaHash(String contraseniaHash) {
        this.contraseniaHash = contraseniaHash;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    
}
