
package controlador;

import dao.IDAOFacade;
import java.util.ArrayList;
import modelos.ModeloProducto;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import observer.Observer;

public class ControladorProducto {

    private final IDAOFacade daoFacade;

    private final List<Observer> observadores = new ArrayList<>();

    private static ControladorProducto instancia;

    private ControladorProducto(IDAOFacade daoFacade) {
        this.daoFacade = daoFacade;
    }

    public static ControladorProducto getInstancia(IDAOFacade daoFacade) {
        if (instancia == null) {
            instancia = new ControladorProducto(daoFacade);
        }
        return instancia;
    }
    
    public void MostrarProductos(JTable tablaTotalProductos) {
        List<ModeloProducto> listaProductos = daoFacade.getProductoDAO().obtenerProductos();

        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("id");
        modelo.addColumn("NombreProd");
        modelo.addColumn("Precio");
        modelo.addColumn("Stock");

        for (ModeloProducto producto : listaProductos) {
            modelo.addRow(new Object[]{
                producto.getIdProducto(),
                producto.getNombre(),
                producto.getPrecioProducto(),
                producto.getStockProducto()
            });
        }

        tablaTotalProductos.setModel(modelo);
    }

    public void AgregarProducto(JTextField nombre, JTextField precioProducto, JTextField stock) {
        try {
            ModeloProducto producto = new ModeloProducto();
            producto.setNombre(nombre.getText());
            producto.setPrecioProducto(Double.parseDouble(precioProducto.getText()));
            producto.setStockProducto(Integer.parseInt(stock.getText()));

            daoFacade.getProductoDAO().agregarProducto(producto);
            notificarObservadores();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al agregar producto: " + e.toString());
        }
    }

    public void Seleccion(JTable totalProducto, JTextField id, JTextField Nombre, JTextField precioProducto, JTextField stock) {
        int fila = totalProducto.getSelectedRow();
        try {
            if (fila >= 0) {
                id.setText(totalProducto.getValueAt(fila, 0).toString());
                Nombre.setText(totalProducto.getValueAt(fila, 1).toString());
                precioProducto.setText(totalProducto.getValueAt(fila, 2).toString());
                stock.setText(totalProducto.getValueAt(fila, 3).toString());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar: " + e.toString());
        }
    }

    public void MoidificaProducto(JTextField id, JTextField nombres, JTextField precioProducto, JTextField stock) {
        try {
            ModeloProducto producto = new ModeloProducto();
            producto.setIdProducto(Integer.parseInt(id.getText()));
            producto.setNombre(nombres.getText());
            producto.setPrecioProducto(Double.parseDouble(precioProducto.getText()));
            producto.setStockProducto(Integer.parseInt(stock.getText()));

            daoFacade.getProductoDAO().modificarProducto(producto);
            notificarObservadores();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al modificar producto: " + e.toString());
        }
    }

    public void limpiarCamposProducto(JTextField id, JTextField Nombre, JTextField precioProducto, JTextField stock) {
        id.setText("");
        Nombre.setText("");
        precioProducto.setText("");
        stock.setText("");
    }

    public void EliminarProducto(JTextField id) {
        try {
            int idProducto = Integer.parseInt(id.getText());
            daoFacade.getProductoDAO().eliminarProducto(idProducto);
            notificarObservadores();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar producto: " + e.toString());
        }
    }
    
    
    // Métodos de observer
    public void agregarObservador(Observer observer) {
        observadores.add(observer);
    }

    private void notificarObservadores() {
        for (Observer o : observadores) {
            o.actualizar();
        }
    }
}
