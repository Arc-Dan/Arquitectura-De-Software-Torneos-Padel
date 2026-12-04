 
package mx.itson.torneospadel.controladores;

import java.util.ArrayList;
import mx.itson.torneospadel.entidades.Club;
import mx.itson.torneospadel.modelos.ClubModel;

 
public class ClubController {
    
    private ClubModel modelo;

    //Inyectar modelo
    public ClubController(ClubModel modelo) {
        this.modelo = modelo;
    }
    
    public boolean crear(Club club){
        return modelo.crear(club);
    }
    
    public boolean editar(Club club){
        return modelo.editar(club);
    }
    
    public boolean eliminar(Club club){
        return modelo.eliminar(club);
    }
    
    public ArrayList<Club> listar(){
      return modelo.listar();
    }
    
    public Club getForID(int id){
         return modelo.getForID(id);
    }
}
