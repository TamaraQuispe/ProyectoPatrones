/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import modelos.ModeloProducto;
import java.util.List;

public interface IProductoDAO {

    List<ModeloProducto> obtenerProductos();

    void agregarProducto(ModeloProducto producto);

    void modificarProducto(ModeloProducto producto);

    void eliminarProducto(int idProducto);

    List<ModeloProducto> buscarProductoPorNombre(String nombreBuscar);
}
