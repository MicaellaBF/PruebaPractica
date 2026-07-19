/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.prueba.controllers;

import ec.edu.ups.prueba.DAO.UsuarioDAO;
import ec.edu.ups.prueba.models.Usuario;

/**
 *
 * @author User
 */
public class UsuarioController {
    private UsuarioDAO usuarioDAO;
    
    public UsuarioController(UsuarioDAO usuarioDAO){
        this.usuarioDAO = usuarioDAO;
    }
    
    public Usuario buscarUsuario(String cedula){
        return usuarioDAO.buscar(cedula);
    }
}
