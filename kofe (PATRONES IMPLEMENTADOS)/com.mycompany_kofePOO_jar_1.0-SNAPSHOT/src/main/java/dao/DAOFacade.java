/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

public class DAOFacade implements IDAOFacade {

    private final ClienteDAO clienteDAO;
    private final ProductoDAO productoDAO;
    private final VentaDAO ventaDAO;
    private final ReporteDAO reporteDAO;

    // Aplicando Singleton
    private static DAOFacade instancia;

    private DAOFacade() {
        clienteDAO = new ClienteDAO();
        productoDAO = new ProductoDAO();
        ventaDAO = new VentaDAO();
        reporteDAO = new ReporteDAO();
    }

    public static DAOFacade getInstancia() {
        if (instancia == null) {
            instancia = new DAOFacade();
        }
        return instancia;
    }

    @Override
    public ClienteDAO getClienteDAO() {
        return clienteDAO;
    }

    @Override
    public ProductoDAO getProductoDAO() {
        return productoDAO;
    }

    @Override
    public VentaDAO getVentaDAO() {
        return ventaDAO;
    }

    @Override
    public ReporteDAO getReporteDAO() {
        return reporteDAO;
    }
}
