package controlador;

import dao.IDAOFacade;
import modelos.ModeloCliente;
import modelos.ModeloProducto;
import java.util.List;
import java.text.DecimalFormat;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import observer.Observer;

public class ControladorVenta {

    private final IDAOFacade daoFacade;

    private static ControladorVenta instancia;

    private ControladorVenta(IDAOFacade daoFacade) {
        this.daoFacade = daoFacade;
    }

    public static ControladorVenta getInstancia(IDAOFacade daoFacade) {
        if (instancia == null) {
            instancia = new ControladorVenta(daoFacade);
        }
        return instancia;
    }

    // Buscar Producto
    public void BuscarProducto(JTextField nombreProducto, JTable tablaProductos) {
        List<ModeloProducto> listaProductos = daoFacade.getProductoDAO().buscarProductoPorNombre(nombreProducto.getText());

        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("id");
        modelo.addColumn("Nombre");
        modelo.addColumn("precioProducto");
        modelo.addColumn("stock");

        for (ModeloProducto producto : listaProductos) {
            modelo.addRow(new Object[]{
                producto.getIdProducto(),
                producto.getNombre(),
                producto.getPrecioProducto(),
                producto.getStockProducto()
            });
        }

        tablaProductos.setModel(modelo);
        tablaProductos.setDefaultEditor(Object.class, null);  // tabla no editable
    }

    // Seleccionar producto para venta
    public void SeleccionarProductoVenta(JTable tablaProducto, JTextField id, JTextField nombres, JTextField precioProducto, JTextField stock, JTextField precioFinal) {
        int fila = tablaProducto.getSelectedRow();
        if (fila >= 0) {
            id.setText(tablaProducto.getValueAt(fila, 0).toString());
            nombres.setText(tablaProducto.getValueAt(fila, 1).toString());
            precioProducto.setText(tablaProducto.getValueAt(fila, 2).toString());
            stock.setText(tablaProducto.getValueAt(fila, 3).toString());
            precioFinal.setText(tablaProducto.getValueAt(fila, 2).toString());
        }
    }

    // Buscar Cliente
    public void BuscarCliente(JTextField nombreCliente, JTable tablaClientes) {
        List<ModeloCliente> listaClientes = daoFacade.getClienteDAO().buscarClientePorNombre(nombreCliente.getText());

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

        tablaClientes.setModel(modelo);
        tablaClientes.setDefaultEditor(Object.class, null);
    }

    // Seleccionar Cliente para venta
    public void SeleccionarclienteVenta(JTable tablaClientes, JTextField id, JTextField nombres, JTextField appaterno, JTextField apmaterno) {
        int fila = tablaClientes.getSelectedRow();
        if (fila >= 0) {
            id.setText(tablaClientes.getValueAt(fila, 0).toString());
            nombres.setText(tablaClientes.getValueAt(fila, 1).toString());
            appaterno.setText(tablaClientes.getValueAt(fila, 2).toString());
            apmaterno.setText(tablaClientes.getValueAt(fila, 3).toString());
        }
    }

    // Pasar productos al resumen de venta
    public void pasarProductosVenta(JTable tablaResumen, JTextField idProducto, JTextField nombreProducto, JTextField precioProducto, JTextField cantidadVenta, JTextField stock) {
        DefaultTableModel modelo = (DefaultTableModel) tablaResumen.getModel();
        int stockDisponible = Integer.parseInt(stock.getText());
        String idProd = idProducto.getText();

        // Validar si la cantidad está vacía
        if (cantidadVenta.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Debe ingresar la cantidad a vender");
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(cantidadVenta.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "La cantidad ingresada no es válida (solo números)");
            return;
        }

        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(null, "La cantidad debe ser mayor a cero");
            return;
        }

    // Validar si el producto ya está en el resumen
    for (int i = 0; i < modelo.getRowCount(); i++) {
        String idExistente = modelo.getValueAt(i, 0).toString();
        if (idExistente.equals(idProd)) {
            JOptionPane.showMessageDialog(null, "El producto ya está registrado");
            return;
        }
    }

    if (cantidad > stockDisponible) {
        JOptionPane.showMessageDialog(null, "La cantidad de venta no puede ser mayor al stock disponible");
        return;
    }

    double precioUnitario = Double.parseDouble(precioProducto.getText());
    double subtotal = precioUnitario * cantidad;

    modelo.addRow(new Object[]{idProd, nombreProducto.getText(), precioUnitario, cantidad, subtotal});
}


    // Eliminar producto del resumen de venta
    public void eliminarProductosSeleccionadosResumentVenta(JTable tablaResumen) {
        DefaultTableModel modelo = (DefaultTableModel) tablaResumen.getModel();
        int fila = tablaResumen.getSelectedRow();
        if (fila != -1) {
            modelo.removeRow(fila);
        } else {
            JOptionPane.showMessageDialog(null, "Seleccione una fila para eliminar");
        }
    }

    // Calcular total e IVA
    public void calcularTotalPagar(JTable tablaResumen, JLabel IVA, JLabel totalPagar) {
        DefaultTableModel modelo = (DefaultTableModel) tablaResumen.getModel();
        double totalSubtotal = 0;
        double iva = 0.18;
        double totaliva = 0;
        DecimalFormat formato = new DecimalFormat("#.##");

        for (int i = 0; i < modelo.getRowCount(); i++) {
            totalSubtotal += (double) modelo.getValueAt(i, 4);
            totaliva = iva * totalSubtotal;
        }
        totalPagar.setText(String.valueOf(formato.format(totalSubtotal)));
        IVA.setText(String.valueOf(formato.format(totaliva)));
    }

    // Crear factura
    public void crearFactura(JTextField codCliente) {
        try {
            int idCliente = Integer.parseInt(codCliente.getText());
            daoFacade.getVentaDAO().crearFactura(idCliente);
            notificarObservadores(); // ACA SE NOTIFICA
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al crear factura: " + e.toString());
        }
    }

    // Registrar detalle de la venta (productos vendidos y stock)
    public void realizarVenta(JTable tablaResumenVenta) {
        DefaultTableModel modelo = (DefaultTableModel) tablaResumenVenta.getModel();
        int filas = modelo.getRowCount();

        try {
            for (int i = 0; i < filas; i++) {
                int idProducto = Integer.parseInt(modelo.getValueAt(i, 0).toString());
                int cantidad = Integer.parseInt(modelo.getValueAt(i, 3).toString());
                double precioVenta = Double.parseDouble(modelo.getValueAt(i, 2).toString());

                daoFacade.getVentaDAO().registrarDetalleVenta(idProducto, cantidad, precioVenta);
                daoFacade.getVentaDAO().actualizarStock(idProducto, cantidad);
            }
            JOptionPane.showMessageDialog(null, "Venta realizada correctamente");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al realizar la venta: " + e.toString());
        }
    }

    // Limpiar campos luego de la venta
    public void limpiarCamposLuegoVenta(
            JTextField buscarCliente, JTable tablaCliente, JTextField buscarProducto, JTable tablaProducto,
            JTextField selectIdCliente, JTextField selectNombreCliente, JTextField selectApPaternoCliente,
            JTextField selectApMaternoCliente, JTextField selectIdProducto, JTextField selectNombreProducto,
            JTextField selectPrecioProducto, JTextField selectStockProducto, JTextField precioVenta,
            JTextField cantidadVenta, JTable tablaResumen, JLabel IVA, JLabel total) {

        buscarCliente.setText("");
        buscarCliente.requestFocus();
        ((DefaultTableModel) tablaCliente.getModel()).setRowCount(0);
        buscarProducto.setText("");
        ((DefaultTableModel) tablaProducto.getModel()).setRowCount(0);

        selectIdCliente.setText("");
        selectNombreCliente.setText("");
        selectApPaternoCliente.setText("");
        selectApMaternoCliente.setText("");

        selectIdProducto.setText("");
        selectNombreProducto.setText("");
        selectPrecioProducto.setText("");
        selectStockProducto.setText("");

        precioVenta.setText("");
        precioVenta.setEnabled(false);
        cantidadVenta.setText("");
        ((DefaultTableModel) tablaResumen.getModel()).setRowCount(0);

        IVA.setText("----");
        total.setText("----");
    }

    // Mostrar última factura
    public void MostrarUltimaFactura(JLabel ultimaFactura) {
        int idUltimaFactura = daoFacade.getVentaDAO().obtenerUltimaFactura();
        ultimaFactura.setText(String.valueOf(idUltimaFactura));
    }
    
    
    //SE IMPLEMENTA EL OBSERVER 
    private final List<Observer> observadores = new ArrayList<>();

    public void agregarObservador(Observer observer) {
        observadores.add(observer);
    }

    private void notificarObservadores() {
        for (Observer o : observadores) {
            o.actualizar();
        }
    }
}
