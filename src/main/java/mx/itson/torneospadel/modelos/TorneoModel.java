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
import mx.itson.torneospadel.entidades.Torneo;

/**
 *
 * @author alumnog
 */
public class TorneoModel {
    private Conexion con;
    private ClubModel clubModel;
    
    // Inyectar Conexion
    public TorneoModel(Conexion con, ClubModel clubModel) {
        this.con = con;
        this.clubModel = clubModel;
    }
        
    public boolean crear(Torneo torneo){
        String sql =
                "INSERT INTO torneos "
                + "(nombre, club_id, fecha, precio, nivel) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            PreparedStatement ps = con.getConnection()
                       .prepareStatement(sql);

            ps.setString(1, torneo.getNombre());
            ps.setInt(2, torneo.getClub().getId());
            ps.setString(3, torneo.getFecha());
            ps.setDouble(4, torneo.getPrecio());
            ps.setInt(5, torneo.getNivel());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {e.printStackTrace();
        return false;
        }
    }
    
    public boolean editar(Torneo torneo){
        String sql =
                "UPDATE torneos "
                + "SET nombre=?, "
                + "club_id=?, "
                + "fecha=?, "
                + "precio=?, "
                + "nivel=? "
                + "WHERE id=?";

        try {
            PreparedStatement ps = con.getConnection()
                       .prepareStatement(sql);

            ps.setString(1, torneo.getNombre());
            ps.setInt(2, torneo.getClub().getId());
            ps.setString(3, torneo.getFecha());
            ps.setDouble(4, torneo.getPrecio());
            ps.setInt(5, torneo.getNivel());
            ps.setInt(6, torneo.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean eliminar(Torneo torneo){
        String sql =
                "DELETE FROM torneos WHERE id=?";

        try {
            PreparedStatement ps = con.getConnection()
                       .prepareStatement(sql);

            ps.setInt(1, torneo.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public ArrayList<Torneo> listar(){ 
        ArrayList<Torneo> lista = new ArrayList<>();

        String sql = "SELECT * FROM torneos";

        try {

            PreparedStatement ps =
                    con.getConnection()
                       .prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                lista.add(
                    new Torneo(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        clubModel.getForID(rs.getInt("club_id")),
                        rs.getString("fecha"),
                        rs.getDouble("precio"),
                        rs.getInt("nivel")
                    )
                );
            }

            rs.close();
            ps.close();

        } catch (SQLException ex) {
            Logger.getLogger(TorneoModel.class.getName())
                    .log(Level.SEVERE, null, ex);
        }

        return lista;
    }

        public void ver(){}
    }
