/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configuracion;

/**
 *
 * @author JANET
 */
public class ConexionFactory {

    public static IConexionBD getConexion(String tipoBD) {
        switch (tipoBD.toUpperCase()) {
            case "MYSQL":
                return CConexion.getInstancia();
            // Futuro: aquí agregas otros motores
            // case "ORACLE": return OracleConexion.getInstancia();
            // case "MONGODB": return MongoDBConexion.getInstancia();
            default:
                throw new IllegalArgumentException("Tipo de base de datos no soportado.");
        }
    }
}