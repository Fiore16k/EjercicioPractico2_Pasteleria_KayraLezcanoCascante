package com.dulceantojo.pasteleria.service.impl;


import com.dulceantojo.pasteleria.domain.CategoriaPostre;
import com.dulceantojo.pasteleria.domain.Postre;
import com.dulceantojo.pasteleria.repository.PostreRepository;
import com.dulceantojo.pasteleria.service.PostreService;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PostreServiceImpl implements PostreService {

    private final PostreRepository postreRepository;

    public PostreServiceImpl(PostreRepository postreRepository) {
        this.postreRepository = postreRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Postre> getPostres(boolean activo) {
        if (activo) {
            return postreRepository.findByActivoTrue();
        }
        return postreRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Postre> getPostre(Integer idPostre) {
        return postreRepository.findById(idPostre);
    }

    @Override
    @Transactional
    public void save(Postre postre) {
        postreRepository.save(postre);
    }

    @Override
    @Transactional
    public void delete(Integer idPostre) {
        postreRepository.deleteById(idPostre);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Postre> getPostresPorCategoria(CategoriaPostre categoriaPostre) {
        return postreRepository
                .findByActivoTrueAndCategoriaPostreOrderByNombreAsc(categoriaPostre);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Postre> buscarPorExistenciasYPrecio(
            BigDecimal precioMinimo,
            BigDecimal precioMaximo) {

        return postreRepository.buscarPorExistenciasYPrecio(
                precioMinimo,
                precioMaximo
        );
    }    
}
