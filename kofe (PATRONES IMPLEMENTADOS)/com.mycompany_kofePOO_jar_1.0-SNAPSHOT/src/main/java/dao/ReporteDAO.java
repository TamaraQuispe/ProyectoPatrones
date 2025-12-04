/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import configuracion.CConexion;
import modelos.ModeloReporteDetalle;
import modelos.ModeloCliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ReporteDAO implements IReporteDAO {

    // Buscar datos de cliente por número de factura
    @Override
    public ModeloCliente obtenerClientePorFactura(int idFactura) {
        ModeloCliente cliente = null;
        String sql = "SELECT cliente.idcliente, cliente.nombres, cliente.ApePaterno, cliente.ApeMaterno "
                   + "FROM factura INNER JOIN cliente ON cliente.idcliente = factura.fkcliente "
                   + "WHERE factura.idfactura = ?";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idFactura);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                cliente = new ModeloCliente();
                cliente.setIdCliente(rs.getInt("idcliente"));
                cliente.setNombres(rs.getString("nombres"));
                cliente.setApePaterno(rs.getString("ApePaterno"));
                cliente.setApeMaterno(rs.getString("ApeMaterno"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar cliente por factura: " + e.toString());
        }
        return cliente;
    }

    // Buscar fecha de la factura
    @Override
    public Date obtenerFechaFactura(int idFactura) {
        Date fecha = null;
        String sql = "SELECT fechaFactura FROM factura WHERE idfactura = ?";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idFactura);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                fecha = rs.getDate("fechaFactura");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener fecha de factura: " + e.toString());
        }
        return fecha;
    }

    // Obtener productos vendidos por factura
    @Override
    public List<ModeloReporteDetalle> obtenerProductosPorFactura(int idFactura) {
        List<ModeloReporteDetalle> lista = new ArrayList<>();
        String sql = "SELECT producto.nombre, detalle.cantidad, detalle.precioVenta "
                   + "FROM detalle INNER JOIN producto ON producto.idproducto = detalle.fkproducto "
                   + "WHERE detalle.fkfactura = ?";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idFactura);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ModeloReporteDetalle detalle = new ModeloReporteDetalle();
                detalle.setNombreProducto(rs.getString("nombre"));
                detalle.setCantidad(rs.getInt("cantidad"));
                detalle.setPrecioVenta(rs.getDouble("precioVenta"));
                lista.add(detalle);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener productos de la factura: " + e.toString());
        }
        return lista;
    }

    // Buscar total de ventas por fecha
    @Override
    public List<ModeloReporteDetalle> obtenerVentasPorFechas(Date desde, Date hasta) {
        List<ModeloReporteDetalle> lista = new ArrayList<>();
        String sql = "SELECT factura.idFactura, factura.fechaFactura, producto.nombre, detalle.cantidad, detalle.precioVenta "
                   + "FROM detalle "
                   + "INNER JOIN factura ON factura.idFactura = detalle.fkfactura "
                   + "INNER JOIN producto ON producto.idproducto = detalle.fkproducto "
                   + "WHERE factura.fechaFactura BETWEEN ? AND ?";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDate(1, desde);
            ps.setDate(2, hasta);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ModeloReporteDetalle detalle = new ModeloReporteDetalle();
                detalle.setIdFactura(rs.getInt("idFactura"));
                detalle.setFechaFactura(rs.getDate("fechaFactura"));
                detalle.setNombreProducto(rs.getString("nombre"));
                detalle.setCantidad(rs.getInt("cantidad"));
                detalle.setPrecioVenta(rs.getDouble("precioVenta"));
                lista.add(detalle);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener ventas por fechas: " + e.toString());
        }
        return lista;
    }
}
