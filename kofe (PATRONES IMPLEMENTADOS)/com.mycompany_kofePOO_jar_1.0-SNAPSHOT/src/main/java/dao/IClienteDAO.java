/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import modelos.ModeloCliente;
import java.util.List;

public interface IClienteDAO {
    
    List<ModeloCliente> obtenerClientes();

    void agregarCliente(ModeloCliente cliente);

    void modificarCliente(ModeloCliente cliente);

    void eliminarCliente(int idCliente);

    List<ModeloCliente> buscarClientePorNombre(String nombreBuscar);
}
