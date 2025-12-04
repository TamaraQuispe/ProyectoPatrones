
package controlador;

import modelos.ModeloCliente;
import modelos.ModeloReporteDetalle;
import com.toedter.calendar.JDateChooser;
import dao.IDAOFacade;
import java.sql.Date;
import java.text.DecimalFormat;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ControladorReportes {

    private final IDAOFacade daoFacade;

    public ControladorReportes(IDAOFacade daoFacade) {
        this.daoFacade = daoFacade;
    }

    public void BuscarFacturaMostrarDatosCliente(JTextField numeroFactura, JLabel numeroFacturaEncontrado, JLabel fechaFacturaEntrado, JLabel nombreCliente, JLabel apPaterno, JLabel apMaterno) {
        try {
            int idFactura = Integer.parseInt(numeroFactura.getText());

            // Obtener cliente desde DAO
            ModeloCliente cliente = daoFacade.getReporteDAO().obtenerClientePorFactura(idFactura);
            Date fechaFactura = daoFacade.getReporteDAO().obtenerFechaFactura(idFactura);

            if (cliente != null && fechaFactura != null) {
                numeroFacturaEncontrado.setText(String.valueOf(idFactura));
                fechaFacturaEntrado.setText(fechaFactura.toString());
                nombreCliente.setText(cliente.getNombres());
                apPaterno.setText(cliente.getApePaterno());
                apMaterno.setText(cliente.getApeMaterno());
            } else {
                numeroFacturaEncontrado.setText("");
                fechaFacturaEntrado.setText("");
                nombreCliente.setText("");
                apPaterno.setText("");
                apMaterno.setText("");
                JOptionPane.showMessageDialog(null, "No se encontró la factura");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al buscar la factura: " + e.toString());
        }
    }

    public void BuscarFacturaMostrarDatosProductos(JTextField numeroFactura, JTable tablaProductos, JLabel IVA, JLabel total) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("N.Producto");
        modelo.addColumn("Cantidad");
        modelo.addColumn("PrecioVenta");
        modelo.addColumn("Subtotal");

        tablaProductos.setModel(modelo);
        try {
            int idFactura = Integer.parseInt(numeroFactura.getText());
            List<ModeloReporteDetalle> listaDetalles = daoFacade.getReporteDAO().obtenerProductosPorFactura(idFactura);

            double totalFactura = 0.0;
            double valorIVA = 0.18;
            DecimalFormat formato = new DecimalFormat("#.##");

            for (ModeloReporteDetalle detalle : listaDetalles) {
                double subtotal = detalle.getCantidad() * detalle.getPrecioVenta();
                totalFactura += subtotal;

                modelo.addRow(new Object[]{
                        detalle.getNombreProducto(),
                        detalle.getCantidad(),
                        detalle.getPrecioVenta(),
                        subtotal
                });
            }

            double totalIVA = totalFactura * valorIVA;

            IVA.setText(formato.format(totalIVA));
            total.setText(formato.format(totalFactura));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al mostrar productos de la factura: " + e.toString());
        }
    }

    public void mostrarTotalVentaPorFecha(JDateChooser desde, JDateChooser hasta, JTable tablaVentasJTable, JLabel totalGeneral) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("idFactura");
        modelo.addColumn("FechaFactura");
        modelo.addColumn("Nproducto");
        modelo.addColumn("Cantidad");
        modelo.addColumn("PrecioVenta");
        modelo.addColumn("Subtotal");

        tablaVentasJTable.setModel(modelo);

        try {
            java.util.Date fechaDesde = desde.getDate();
            java.util.Date fechaHasta = hasta.getDate();

            if (fechaDesde == null || fechaHasta == null) {
                JOptionPane.showMessageDialog(null, "Por favor selecciona ambas fechas.");
                return;
            }

            Date fechaDesdeSQL = new Date(fechaDesde.getTime());
            Date fechaHastaSQL = new Date(fechaHasta.getTime());

            List<ModeloReporteDetalle> listaVentas = daoFacade.getReporteDAO().obtenerVentasPorFechas(fechaDesdeSQL, fechaHastaSQL);

            double totalFactura = 0.0;
            DecimalFormat formato = new DecimalFormat("#.##");

            for (ModeloReporteDetalle venta : listaVentas) {
                double subtotal = venta.getCantidad() * venta.getPrecioVenta();
                totalFactura += subtotal;

                modelo.addRow(new Object[]{
                        venta.getIdFactura(),
                        venta.getFechaFactura(),
                        venta.getNombreProducto(),
                        venta.getCantidad(),
                        venta.getPrecioVenta(),
                        subtotal
                });
            }

            totalGeneral.setText(formato.format(totalFactura));

            tablaVentasJTable.setDefaultEditor(Object.class, null);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al buscar los ingresos por fechas: " + e.toString());
        }
    }
}
