/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.prueba.controllers;

import ec.edu.ups.prueba.DAO.LibroDAO;
import ec.edu.ups.prueba.models.Libro;

/**
 *
 * @author User
 */
public class LibroController {
    private LibroDAO libroDAO;
    
    public LibroController(LibroDAO libroDAO){
        this.libroDAO = libroDAO;
    }
    
    public Libro buscarLibro(String isbn){
        return libroDAO.buscar(isbn);
    }
}
