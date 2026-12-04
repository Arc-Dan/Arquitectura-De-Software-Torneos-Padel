/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.torneospadel.config;

import mx.itson.torneospadel.controladores.*;
import mx.itson.torneospadel.modelos.*;

/**
 *
 * @author dag13
 */
public class AppContext {
    
    // Esta clase será la encargada de crear todo el árbol de dependencias una sola vez
    private static final Conexion CONEXION =
            Conexion.getInstance();

    private static final ClubModel CLUB_MODEL =
            new ClubModel(CONEXION);

    private static final UsuarioModel USUARIO_MODEL =
        new UsuarioModel(CONEXION);
    
    private static final JugadorModel JUGADOR_MODEL =
            new JugadorModel(CONEXION);

    private static final TorneoModel TORNEO_MODEL =
            new TorneoModel(
                    CONEXION,
                    CLUB_MODEL
            );

    private static final ClubController CLUB_CONTROLLER =
            new ClubController(CLUB_MODEL);
    
    private static final UsuarioController USUARIO_CONTROLLER =
            new UsuarioController(USUARIO_MODEL);

    private static final JugadorController JUGADOR_CONTROLLER =
            new JugadorController(JUGADOR_MODEL);

    private static final TorneoController TORNEO_CONTROLLER =
            new TorneoController(TORNEO_MODEL);

    public static ClubController clubController() {
        return CLUB_CONTROLLER;
    }
    
    public static UsuarioController usuarioController() {
        return USUARIO_CONTROLLER;
    }

    public static JugadorController jugadorController() {
        return JUGADOR_CONTROLLER;
    }

    public static TorneoController torneoController() {
        return TORNEO_CONTROLLER;
    }
}
