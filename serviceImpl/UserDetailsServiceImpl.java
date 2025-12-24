package cibertec.com.serviceImpl;

import org.springframework.security.core.userdetails.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import cibertec.com.config.CustomUser;
import cibertec.com.dao.IUsuarioDAO;
import cibertec.com.model.Usuario;

@Service
public class UserDetailsServiceImpl implements UserDetailsService { // LA CLAVE ES ESTA INTERFAZ

    @Autowired
    private IUsuarioDAO usuarioDao;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioDao.findByCorreo(username);
        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }
        return User.builder()
                .username(usuario.getCorreo())
                .password(usuario.getContrasena())
                .roles(usuario.getRol().replace("ROLE_", "")) // Spring agrega ROLE_ automáticamente
                .build();
    }
}