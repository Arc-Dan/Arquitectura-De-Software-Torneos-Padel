/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.torneospadel.modelos;

import mx.itson.torneospadel.entidades.Usuario;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
/**
 *
 * @author dag13
 */
public class UsuarioModel {
    private Conexion con;

    // Inyectar Conexion
    public UsuarioModel(Conexion con) {
        this.con = con;
    }
    
    public Usuario login(String nombre, String passwordHash) {
        String sql =
            "SELECT * FROM usuarios "
          + "WHERE nombre=? "
          + "AND contrasenia_hash=?";

        try{
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setString(2, passwordHash);

            ResultSet rs =
                ps.executeQuery();

            if(rs.next()){

                return new Usuario(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("contrasenia_hash"),
                    rs.getString("rol")
                );
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return null;
    }
    
    public boolean crear(Usuario usuario){

        String sql =
                "INSERT INTO usuarios "
              + "(nombre, contrasenia_hash, rol) "
              + "VALUES (?, ?, ?)";

        try{

            PreparedStatement ps =
                    con.getConnection()
                       .prepareStatement(sql);

            ps.setString(
                    1,
                    usuario.getNombre()
            );

            ps.setString(
                    2,
                    usuario.getContraseniaHash()
            );

            ps.setString(
                    3,
                    usuario.getRol()
            );

            return ps.executeUpdate() > 0;

        }catch(Exception e){

            e.printStackTrace();
            return false;

        }

    }
}
