package controlador;


import dao.IDAOFacade;
import java.util.ArrayList;
import modelos.ModeloCliente;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import observer.Observer;

public class ControladorCliente {

    private final IDAOFacade daoFacade;

    private static ControladorCliente instancia;

    private final List<Observer> observadores = new ArrayList<>();

    private ControladorCliente(IDAOFacade daoFacade) {
        this.daoFacade = daoFacade;
    }

    public static ControladorCliente getInstancia(IDAOFacade daoFacade) {
        if (instancia == null) {
            instancia = new ControladorCliente(daoFacade);
        }
        return instancia;
    }

    public void MostrarClientes(JTable tablaTotalClientes) {
        List<ModeloCliente> listaClientes = daoFacade.getClienteDAO().obtenerClientes();

        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("id");
        modelo.addColumn("Nombres");
        modelo.addColumn("ApPaterno");
        modelo.addColumn("ApMaterno");

        for (ModeloCliente cliente : listaClientes) {
            modelo.addRow(new Object[]{
                cliente.getIdCliente(),
                cliente.getNombres(),
                cliente.getApePaterno(),
                cliente.getApeMaterno()
            });
        }

        tablaTotalClientes.setModel(modelo);
    }

    public void AgregarCliente(JTextField nombres, JTextField appaterno, JTextField apmaterno) {
        try {
            ModeloCliente cliente = new ModeloCliente();
            cliente.setNombres(nombres.getText());
            cliente.setApePaterno(appaterno.getText());
            cliente.setApeMaterno(apmaterno.getText());

            daoFacade.getClienteDAO().agregarCliente(cliente);
            notificarObservadores();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al agregar cliente: " + e.toString());
        }
    }

    public void Seleccion(JTable totalcliente, JTextField id, JTextField Nombre, JTextField appaterno, JTextField apmaterno) {
        int fila = totalcliente.getSelectedRow();
        try {
            if (fila >= 0) {
                id.setText(totalcliente.getValueAt(fila, 0).toString());
                Nombre.setText(totalcliente.getValueAt(fila, 1).toString());
                appaterno.setText(totalcliente.getValueAt(fila, 2).toString());
                apmaterno.setText(totalcliente.getValueAt(fila, 3).toString());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar: " + e.toString());
        }
    }

    public void MoidificaCliente(JTextField id, JTextField nombres, JTextField appaterno, JTextField apmaterno) {
        try {
            ModeloCliente cliente = new ModeloCliente();
            cliente.setIdCliente(Integer.parseInt(id.getText()));
            cliente.setNombres(nombres.getText());
            cliente.setApePaterno(appaterno.getText());
            cliente.setApeMaterno(apmaterno.getText());

           daoFacade.getClienteDAO().modificarCliente(cliente);
           notificarObservadores();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al modificar cliente: " + e.toString());
        }
    }

    public void limpiarCamposClientes(JTextField id, JTextField Nombre, JTextField appaterno, JTextField apmaterno) {
        id.setText("");
        Nombre.setText("");
        appaterno.setText("");
        apmaterno.setText("");
    }

    public void EliminarClientes(JTextField id) {
        try {
            int idCliente = Integer.parseInt(id.getText());
            daoFacade.getClienteDAO().eliminarCliente(idCliente);
            notificarObservadores();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar cliente: " + e.toString());
        }
    }
    
    // Métodos del Observer
    public void agregarObservador(Observer observer) {
        observadores.add(observer);
    }

    private void notificarObservadores() {
        for (Observer o : observadores) {
            o.actualizar();
        }
    }

}
