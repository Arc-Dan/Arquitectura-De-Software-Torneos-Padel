 
package mx.itson.torneospadel.controladores;
 
import java.util.ArrayList;
import mx.itson.torneospadel.entidades.Torneo;
import mx.itson.torneospadel.modelos.TorneoModel;

public class TorneoController {
    private TorneoModel modelo;

    //Inyectar modelo
    public TorneoController(TorneoModel modelo) {
        this.modelo = modelo;
    }
    
    public boolean crear(Torneo torneo){
        return modelo.crear(torneo);
    }
    
    public boolean editar(Torneo torneo){
        return modelo.editar(torneo);
    }
    
    public boolean eliminar(Torneo torneo){
        return modelo.eliminar(torneo);
    }
    
    public ArrayList<Torneo> listar(){
        return modelo.listar();
    }
    
    public void ver(){}
}
