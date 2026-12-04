package com.dulceantojo.pasteleria.service.impl;

import com.dulceantojo.pasteleria.domain.CategoriaPostre;
import com.dulceantojo.pasteleria.repository.CategoriaPostreRepository;
import com.dulceantojo.pasteleria.service.CategoriaPostreService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class CategoriaPostreServiceImpl implements CategoriaPostreService {

    private final CategoriaPostreRepository categoriaPostreRepository;

    public CategoriaPostreServiceImpl(CategoriaPostreRepository categoriaPostreRepository) {
        this.categoriaPostreRepository = categoriaPostreRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaPostre> getCategorias(boolean activo) {
        if (activo) {
            return categoriaPostreRepository.findByActivoTrue();
        }
        return categoriaPostreRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CategoriaPostre> getCategoria(Integer idCategoria) {
        return categoriaPostreRepository.findById(idCategoria);
    }

    @Override
    @Transactional
    public void save(CategoriaPostre categoriaPostre) {
        categoriaPostreRepository.save(categoriaPostre);
    }

    @Override
    @Transactional
    public void delete(Integer idCategoria) {
        categoriaPostreRepository.deleteById(idCategoria);
    }
    
}
