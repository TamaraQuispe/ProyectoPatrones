/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import modelos.ModeloCliente;
import modelos.ModeloReporteDetalle;
import java.sql.Date;
import java.util.List;

public interface IReporteDAO {

    ModeloCliente obtenerClientePorFactura(int idFactura);

    Date obtenerFechaFactura(int idFactura);

    List<ModeloReporteDetalle> obtenerProductosPorFactura(int idFactura);

    List<ModeloReporteDetalle> obtenerVentasPorFechas(Date desde, Date hasta);
}
