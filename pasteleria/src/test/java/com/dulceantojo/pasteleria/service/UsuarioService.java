
package com.dulceantojo.pasteleria.service;

import com.dulceantojo.pasteleria.domain.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<Usuario> getUsuarios();

    Optional<Usuario> getUsuario(Integer idUsuario);

    Optional<Usuario> getUsuarioPorUsername(String username);

    Optional<Usuario> getUsuarioPorCorreo(String correo);

    Optional<Usuario> getUsuarioPorToken(String token);

    void save(Usuario usuario);

    void delete(Integer idUsuario);

    void activarUsuario(String token);    
}
