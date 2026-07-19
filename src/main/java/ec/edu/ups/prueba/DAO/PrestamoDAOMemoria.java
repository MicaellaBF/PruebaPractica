/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.prueba.DAO;

import ec.edu.ups.prueba.models.Estado;
import ec.edu.ups.prueba.models.Prestamo;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class PrestamoDAOMemoria implements PrestamoDAO{
    private List<Prestamo> prestamos;
    
    public PrestamoDAOMemoria(){
        prestamos = new ArrayList<>();
    }

    @Override
    public void crear(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    @Override
    public void devolver(Prestamo prestamo) {
        prestamo.setEstado(Estado.Devuelto);
    }

    @Override
    public List<Prestamo> listarPrestamos(String cedula) {
        List<Prestamo> filtro = new ArrayList<>();
        for (Prestamo prestamo :prestamos) {
            if(prestamo.getUsuario().getCedula().equals(cedula)){
                filtro.add(prestamo);
            }
        }
        return filtro;
    }

    @Override
    public List<Prestamo> listar() {
        return prestamos;
    }
}
