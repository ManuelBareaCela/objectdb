package main;

import conexion.conexionDB;
import interfaz.MenuUsuario;

public class App {

    public static void main(String[] args) {
        conexionDB.init();
        try {
            MenuUsuario menu = new MenuUsuario();
            menu.iniciar();
        } finally {
        conexionDB.close();
        }
    }
}