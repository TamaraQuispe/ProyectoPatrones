
package com.mycompany.kofepoo;

import configuracion.ConexionFactory;
import configuracion.IConexionBD;

public class KofePOO {
    public static void main(String[] args) {
        IConexionBD conexion = ConexionFactory.getConexion("MYSQL");

        if (conexion.getConexion() != null) {
            formularios.MenuPrincipal objetoMenuPrincipal = new formularios.MenuPrincipal();
            objetoMenuPrincipal.setVisible(true);
        } else {
            System.out.println("No se pudo conectar a la base de datos.");
        }
    }
}