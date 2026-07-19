/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ec.edu.ups.prueba.DAO;

import ec.edu.ups.prueba.models.Usuario;

/**
 *
 * @author User
 */
public interface UsuarioDAO {
    Usuario buscar(String cedula);
}
