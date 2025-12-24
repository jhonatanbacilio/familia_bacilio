package cibertec.com.config;

import java.util.Arrays;
import java.util.Collection;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import cibertec.com.model.Usuario;

public class CustomUser implements UserDetails {
    private Usuario usuario;

    public CustomUser(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Asignamos el rol que viene de tu base de datos
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority(usuario.getRol());
        return Arrays.asList(authority);
    }

    @Override
    public String getPassword() { return usuario.getContrasena(); }

    @Override
    public String getUsername() { return usuario.getCorreo(); }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return true; }
}