
package com.dulceantojo.pasteleria.service;

import com.dulceantojo.pasteleria.domain.Rol;
import java.util.List;
import java.util.Optional;

public interface RolService {

    List<Rol> getRoles();

    Optional<Rol> getRol(Integer idRol);

    void save(Rol rol);

    void delete(Integer idRol);    
}
