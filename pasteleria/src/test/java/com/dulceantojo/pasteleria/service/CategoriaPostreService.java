package com.dulceantojo.pasteleria.service;

import com.dulceantojo.pasteleria.domain.CategoriaPostre;
import java.util.List;
import java.util.Optional;


public interface CategoriaPostreService {

    List<CategoriaPostre> getCategorias(boolean activo);

    Optional<CategoriaPostre> getCategoria(Integer idCategoria);

    void save(CategoriaPostre categoriaPostre);

    void delete(Integer idCategoria);
}
