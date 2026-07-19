/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ec.edu.ups.prueba.DAO;

import ec.edu.ups.prueba.models.Prestamo;
import java.util.List;

/**
 *
 * @author User
 */
public interface PrestamoDAO {
    void crear(Prestamo prestamo);
    void devolver(Prestamo prestamo);
    List<Prestamo> listarPrestamos(String cedula);
    List<Prestamo> listar();
}
