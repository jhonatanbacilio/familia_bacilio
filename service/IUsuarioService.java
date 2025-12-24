package cibertec.com.service;

import cibertec.com.model.Usuario;

public interface IUsuarioService {
    public Usuario saveUsuario(Usuario usuario);
    // Agrega esta línea para quitar el error del controlador
    Usuario getUserById(Integer id); 
}