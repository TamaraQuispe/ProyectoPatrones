/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import configuracion.CConexion;
import modelos.ModeloCliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ClienteDAO implements IClienteDAO {

    // Obtener lista completa de clientes
    @Override
    public List<ModeloCliente> obtenerClientes() {
        List<ModeloCliente> lista = new ArrayList<>();
        String sql = "SELECT idcliente, nombres, ApePaterno, ApeMaterno FROM cliente";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                ModeloCliente cliente = new ModeloCliente();
                cliente.setIdCliente(rs.getInt("idcliente"));
                cliente.setNombres(rs.getString("nombres"));
                cliente.setApePaterno(rs.getString("ApePaterno"));
                cliente.setApeMaterno(rs.getString("ApeMaterno"));
                lista.add(cliente);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener clientes: " + e.toString());
        }
        return lista;
    }

    // Agregar cliente
    @Override
    public void agregarCliente(ModeloCliente cliente) {
        String sql = "INSERT INTO cliente (nombres, ApePaterno, ApeMaterno) VALUES (?, ?, ?)";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cliente.getNombres());
            ps.setString(2, cliente.getApePaterno());
            ps.setString(3, cliente.getApeMaterno());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cliente agregado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar cliente: " + e.toString());
        }
    }

    // Modificar cliente
    @Override
    public void modificarCliente(ModeloCliente cliente) {
        String sql = "UPDATE cliente SET nombres = ?, ApePaterno = ?, ApeMaterno = ? WHERE idcliente = ?";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cliente.getNombres());
            ps.setString(2, cliente.getApePaterno());
            ps.setString(3, cliente.getApeMaterno());
            ps.setInt(4, cliente.getIdCliente());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cliente modificado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar cliente: " + e.toString());
        }
    }

    // Eliminar cliente
    @Override
    public void eliminarCliente(int idCliente) {
        String sql = "DELETE FROM cliente WHERE idcliente = ?";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idCliente);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cliente eliminado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar cliente: " + e.toString());
        }
    }

    // Buscar cliente por nombre (para búsqueda en formulario)
    @Override
    public List<ModeloCliente> buscarClientePorNombre(String nombreBuscar) {
        List<ModeloCliente> lista = new ArrayList<>();
        String sql = "SELECT idcliente, nombres, ApePaterno, ApeMaterno FROM cliente WHERE nombres LIKE ?";
        try {
            Connection con = CConexion.getInstancia().getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + nombreBuscar + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ModeloCliente cliente = new ModeloCliente();
                cliente.setIdCliente(rs.getInt("idcliente"));
                cliente.setNombres(rs.getString("nombres"));
                cliente.setApePaterno(rs.getString("ApePaterno"));
                cliente.setApeMaterno(rs.getString("ApeMaterno"));
                lista.add(cliente);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar cliente: " + e.toString());
        }
        return lista;
    }
}
