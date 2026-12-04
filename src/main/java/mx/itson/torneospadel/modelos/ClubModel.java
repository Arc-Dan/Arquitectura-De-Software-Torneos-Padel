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
import mx.itson.torneospadel.entidades.Club;

/**
 *
 * @author alumnog
 */
public class ClubModel {
    
    private Conexion con;

    // Inyectar Conexion
    public ClubModel(Conexion con) {
        this.con = con;
    }
    
    public boolean crear(Club club){ 
        String sql =
                "INSERT INTO clubs "
                + "(nombre, direccion, ciudad, telefono) "
                + "VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = con.getConnection()
                       .prepareStatement(sql);

            ps.setString(1, club.getNombre());
            ps.setString(2, club.getDireccion());
            ps.setString(3, club.getCiudad());
            ps.setString(4, club.getTelefono());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {e.printStackTrace();
        return false;
        }
    }
    
    public boolean editar(Club club){
        String sql =
                "UPDATE clubs "
                + "SET nombre=?, "
                + "direccion=?, "
                + "ciudad=?, "
                + "telefono=? "
                + "WHERE id=?";

        try {
            PreparedStatement ps = con.getConnection()
                       .prepareStatement(sql);

            ps.setString(1, club.getNombre());
            ps.setString(2, club.getDireccion());
            ps.setString(3, club.getCiudad());
            ps.setString(4, club.getTelefono());
            ps.setInt(5, club.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean eliminar(Club club){
        String sql =
                "DELETE FROM clubs WHERE id=?";

        try {
            PreparedStatement ps = con.getConnection()
                       .prepareStatement(sql);

            ps.setInt(1, club.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public ArrayList<Club> listar(){ 
        ArrayList<Club> lista = new ArrayList<>();

        String sql = "SELECT * FROM clubs";

        try {

            PreparedStatement ps =
                    con.getConnection()
                       .prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                lista.add(
                    new Club(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("direccion"),
                        rs.getString("ciudad"),
                        rs.getString("telefono")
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
    
    public Club getForID(int id){
    Club club = null;

    String sql =
            "SELECT * FROM clubs WHERE id = ?";

    try {

        PreparedStatement ps =
                con.getConnection()
                   .prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            club = new Club(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("direccion"),
                    rs.getString("ciudad"),
                    rs.getString("telefono")
            );

        }

        rs.close();
        ps.close();

    } catch (SQLException ex) {

        Logger.getLogger(ClubModel.class.getName())
                .log(Level.SEVERE, null, ex);

    }

    return club;
   }
    
    
    
}
