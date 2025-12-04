/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

/**
 *
 * @author JANET
 */
public interface IDAOFacade {
    ClienteDAO getClienteDAO();
    ProductoDAO getProductoDAO();
    VentaDAO getVentaDAO();
    ReporteDAO getReporteDAO();
}

