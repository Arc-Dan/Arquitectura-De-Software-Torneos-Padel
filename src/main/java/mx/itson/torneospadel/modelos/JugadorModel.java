/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.torneospadel.modelos;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import mx.itson.torneospadel.entidades.Jugador;

/**
 *
 * @author alumnog
 */
public class JugadorModel {
  
    private Conexion con;

    // Inyectar Conexion
    public JugadorModel(Conexion con) {
        this.con = con;
    } 
    
    public boolean crear(Jugador jugador){ 
        String sql =
                "INSERT INTO jugadores "
                + "(nombre, correo, telefono, nivel, ciudad, edad) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement ps = con.getConnection()
                       .prepareStatement(sql);

            ps.setString(1, jugador.getNombre());
            ps.setString(2, jugador.getCorreo());
            ps.setString(3, jugador.getTelefono());
            ps.setInt(4, jugador.getNivel());
            ps.setString(5, jugador.getCiudad());
            ps.setInt(6, jugador.getEdad());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {e.printStackTrace();
        return false;
        }
    }
    
    public boolean editar(Jugador jugador){
        String sql =
                "UPDATE jugadores "
                + "SET nombre=?, "
                + "correo=?, "
                + "telefono=?, "
                + "nivel=?, "
                + "ciudad=?, "
                + "edad=? "
                + "WHERE id=?";

        try {
            PreparedStatement ps = con.getConnection()
                       .prepareStatement(sql);

            ps.setString(1, jugador.getNombre());
            ps.setString(2, jugador.getCorreo());
            ps.setString(3, jugador.getTelefono());
            ps.setInt(4, jugador.getNivel());
            ps.setString(5, jugador.getCiudad());
            ps.setInt(6, jugador.getEdad());
            ps.setInt(7, jugador.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean eliminar(Jugador jugador){
        String sql =
                "DELETE FROM jugadores WHERE id=?";

        try {
            PreparedStatement ps = con.getConnection()
                       .prepareStatement(sql);

            ps.setInt(1, jugador.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public ArrayList<Jugador> listar(){
        ArrayList<Jugador> lista = new ArrayList<>();

        String sql = "SELECT * FROM jugadores";

        try {

            PreparedStatement ps =
                    con.getConnection()
                       .prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                lista.add(
                    new Jugador(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getInt("nivel"),
                        rs.getString("ciudad"),
                        rs.getInt("edad")
                    )
                );
            }

            rs.close();
            ps.close();

        } catch (SQLException ex) {
            Logger.getLogger(ClubModel.class.getName())
                    .log(Level.SEVERE, null, ex);
        }

        return lista;
    }
     
    public void ver(){}
    
    public void iniciarSesion(){
    
    } 

 
    
}
