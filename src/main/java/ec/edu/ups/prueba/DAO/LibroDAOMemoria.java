/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.prueba.DAO;

import ec.edu.ups.prueba.models.Libro;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class LibroDAOMemoria implements LibroDAO{
    private List<Libro> libros;
    
    public LibroDAOMemoria(){
        libros = new ArrayList<>();
        libros.add(new Libro("ABC123", "Las Aventuras", "Juan Gomez", 2006));
    }

    @Override
    public Libro buscar(String isbn) {
        for (Libro libro : libros) {
            if(libro.getIsbn().equals(isbn)){
                return libro;
            }
        }
        return null;
    }
}
