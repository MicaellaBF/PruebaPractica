/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.prueba.controllers;

import ec.edu.ups.prueba.DAO.PrestamoDAO;
import ec.edu.ups.prueba.models.Estado;
import ec.edu.ups.prueba.models.Libro;
import ec.edu.ups.prueba.models.Prestamo;
import ec.edu.ups.prueba.models.Usuario;
import ec.edu.ups.prueba.views.ConsultarPrestamosView;
import ec.edu.ups.prueba.views.RegistrarPrestamoView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 *
 * @author User
 */
public class PrestamoController {
    private PrestamoDAO prestamoDAO;
    private UsuarioController usuarioController;
    private LibroController libroController;
    private ConsultarPrestamosView consultarPrestamosView;
    private RegistrarPrestamoView registrarPrestamosView;
    
    public PrestamoController(PrestamoDAO prestamoDAO, UsuarioController usuarioController, LibroController libroController, 
            ConsultarPrestamosView consultarPrestamosView, RegistrarPrestamoView registrarPrestamoView){
        this.prestamoDAO = prestamoDAO;
        this.libroController = libroController;
        this.usuarioController = usuarioController;
        this.consultarPrestamosView = consultarPrestamosView;
        this.registrarPrestamosView = registrarPrestamoView;
        configurarEventosCrearPrestamo();
        configurarEventosBuscar();
        configurarEventosDevolver();
    }
    
    public void crearPrestamo() throws ParseException{
        String cedula = registrarPrestamosView.getTxtCedula().getText();
        String isbn = registrarPrestamosView.getTxtIsbn().getText();
        String fechaPrestamoStr = registrarPrestamosView.getTxtPrestamo().getText();
        String fechaDevolucionStr = registrarPrestamosView.getTxtDevolucion().getText();
        if(cedula.isEmpty() || isbn.isEmpty() || fechaDevolucionStr.isEmpty()|| fechaPrestamoStr.isEmpty()){
            registrarPrestamosView.mostrarInformacion("Los campos no pueden estar vacios");
            return;
        }
        
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        Date fechaPrestamo= formato.parse(fechaPrestamoStr);
        Date fechaDevolucion = formato.parse(fechaDevolucionStr);
        
        Usuario usuario = usuarioController.buscarUsuario(cedula);
        Libro libro = libroController.buscarLibro(isbn);
        
        if(usuario==null){
            registrarPrestamosView.mostrarInformacion("No existe ese usuario");
            return;
        }
        if(libro == null){
            registrarPrestamosView.mostrarInformacion("No existe ese libro");
            return;
        }
        
        boolean libroOcupado = false;
        for(Prestamo prestamo: prestamoDAO.listar()){
            if(prestamo.getLibro().getIsbn().equals(isbn) && prestamo.getEstado()== Estado.Activo){
                libroOcupado = true;
                break;
            }
        }
        if(libroOcupado){
            registrarPrestamosView.mostrarInformacion("El libro solicitado ya se encuentra bajo un préstamo activo");
            return;
        }
        Prestamo prestamo = new Prestamo(fechaPrestamo, fechaDevolucion, Estado.Activo, libro, usuario);
        prestamoDAO.crear(prestamo);
        registrarPrestamosView.mostrarInformacion("Prestamo exitoso");
    }
    public void configurarEventosCrearPrestamo(){
        registrarPrestamosView.getBtnRegistrar().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    crearPrestamo();
                } catch (ParseException ex) {
                    registrarPrestamosView.mostrarInformacion("La fecha debe escribirse dd/MM/yyyy");
                }
            }
            
        });
    }
    
    public void listarPrestamos(){
        String cedula = consultarPrestamosView.getTxtCedula().getText();
        if (cedula.isEmpty()) {
            consultarPrestamosView.mostrarInformacion("Por favor ingresar una cedula");
            return;
        }

        List<Prestamo> listaFiltrada = prestamoDAO.listarPrestamos(cedula);

        if (listaFiltrada.isEmpty()) {
            consultarPrestamosView.mostrarInformacion("No se encontraron prestamos para la cedula ingresada");
            return;
        }
        consultarPrestamosView.cargarDatos(listaFiltrada);
    }
    
    public void configurarEventosBuscar(){
        consultarPrestamosView.getBtnBuscar().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                listarPrestamos();
            }  
        });
    }
    
    public void devolverPrestamos(){
        int seleccionado = consultarPrestamosView.getTblPrestamos().getSelectedRow();
        if (seleccionado == -1) {
            consultarPrestamosView.mostrarInformacion("Seleccione un prestamo de la tabla para ser devuelto");
            return;
        }
        String isbn = consultarPrestamosView.getTblPrestamos().getValueAt(seleccionado, 0).toString();
        String cedula = consultarPrestamosView.getTxtCedula().getText();
        
        Prestamo prestamoAEditar = null;
        for (Prestamo prestamo : prestamoDAO.listarPrestamos(cedula)) {
            if (prestamo.getLibro().getIsbn().equals(isbn) && prestamo.getEstado() == Estado.Activo) {
                prestamoAEditar = prestamo;
                break;
            }
            
        }
        if(prestamoAEditar!=null){
            boolean confirmado = consultarPrestamosView.confirmarEliminacion("Esta seguro que deseadevolver el libro");
            if(confirmado){
                prestamoAEditar.setEstado(Estado.Devuelto);
                consultarPrestamosView.mostrarInformacion("Libro devuelto exitosamente");
                listarPrestamos();
            }  
        }else{
            consultarPrestamosView.mostrarInformacion("No se pudo encontrar un préstamo activo para este libro");
        } 
    }
    
    public void configurarEventosDevolver(){
        consultarPrestamosView.getBtnDevolver().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                devolverPrestamos();
            }  
        });
    } 
}
