/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

public class DAOFactory {

    public static IClienteDAO getClienteDAO() {
        return new ClienteDAO();
    }

    public static IProductoDAO getProductoDAO() {
        return new ProductoDAO();
    }

    public static IVentaDAO getVentaDAO() {
        return new VentaDAO();
    }

    public static IReporteDAO getReporteDAO() {
        return new ReporteDAO();
    }
}
