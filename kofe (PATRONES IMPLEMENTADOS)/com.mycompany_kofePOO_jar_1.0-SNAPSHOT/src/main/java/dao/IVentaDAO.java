/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

public interface IVentaDAO {

    void crearFactura(int idCliente);

    void registrarDetalleVenta(int idProducto, int cantidad, double precioVenta);

    void actualizarStock(int idProducto, int cantidadVendida);

    int obtenerUltimaFactura();
}
