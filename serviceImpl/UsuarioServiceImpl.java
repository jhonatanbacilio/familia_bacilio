package cibertec.com.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cibertec.com.dao.IUsuarioDAO;
import cibertec.com.model.Usuario;
import cibertec.com.service.IUsuarioService;

@Service
public class UsuarioServiceImpl implements IUsuarioService {

	@Autowired
	private IUsuarioDAO usuarioDao;

	@Override
	public Usuario saveUsuario(Usuario usuario) {
		return usuarioDao.save(usuario);
	}

	// Agrega este método para solucionar el error del controlador
	@Override
	public Usuario getUserById(Integer id) {
		return usuarioDao.findById(id).orElse(null);
	}
}