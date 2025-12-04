
package configuracion;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class CConexion implements IConexionBD {
    private static CConexion instancia; // Singleton
    private Connection conectar = null;

    private String usuario = "root";
    private String Contrasenia = "root";
    private String bd = "kofe";
    private String ip = "localhost";
    private String puerto = "3306";

    private String cadena = "jdbc:mysql://" + ip + ":" + puerto + "/" + bd;

    private CConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conectar = DriverManager.getConnection(cadena, usuario, Contrasenia);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se conectó a la BD: " + e.toString());
        }
    }

    public static synchronized CConexion getInstancia() {
        if (instancia == null) {
            instancia = new CConexion();
        }
        return instancia;
    }

    @Override
    public Connection getConexion() {
        return conectar;
    }

    @Override
    public void cerrarConexion() {
        try {
            if (conectar != null && !conectar.isClosed()) {
                conectar.close();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cerrar conexión: " + e.toString());
        }
    }
}
