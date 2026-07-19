/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.prueba.DAO;

import ec.edu.ups.prueba.models.Usuario;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class UsuarioDAOMemoria implements UsuarioDAO{
    private List<Usuario> usuarios;
    
    public UsuarioDAOMemoria(){
        usuarios = new ArrayList<>();
        usuarios.add(new Usuario("Pepito Farias", "2450676396", "0993945683", "Americas"));
    }

    @Override
    public Usuario buscar(String cedula) {
        for (Usuario usuario : usuarios) {
            if(usuario.getCedula().equals(cedula)){
                return usuario;
            }
        }
        return null;
    }
}
