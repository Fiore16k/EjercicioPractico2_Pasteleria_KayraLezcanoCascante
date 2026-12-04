
package com.dulceantojo.pasteleria.service.impl;

import com.dulceantojo.pasteleria.domain.Rol;
import com.dulceantojo.pasteleria.repository.RolRepository;
import com.dulceantojo.pasteleria.service.RolService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RolServiceImpl implements RolService {

    private final RolRepository rolRepository;

    public RolServiceImpl(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rol> getRoles() {
        return rolRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Rol> getRol(Integer idRol) {
        return rolRepository.findById(idRol);
    }

    @Override
    @Transactional
    public void save(Rol rol) {
        rolRepository.save(rol);
    }

    @Override
    @Transactional
    public void delete(Integer idRol) {
        rolRepository.deleteById(idRol);
    }    
}
