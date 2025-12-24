package cibertec.com.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import cibertec.com.model.Usuario;

public interface IUsuarioDAO extends JpaRepository<Usuario, Integer> {
    // Buscador por correo para el futuro Login
	public Usuario findByCorreo(String correo);
}