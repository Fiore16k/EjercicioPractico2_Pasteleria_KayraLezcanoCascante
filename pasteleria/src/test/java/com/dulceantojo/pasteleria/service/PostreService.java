
package com.dulceantojo.pasteleria.service;

import com.dulceantojo.pasteleria.domain.CategoriaPostre;
import com.dulceantojo.pasteleria.domain.Postre;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface PostreService {

    List<Postre> getPostres(boolean activo);

    Optional<Postre> getPostre(Integer idPostre);

    void save(Postre postre);

    void delete(Integer idPostre);

    List<Postre> getPostresPorCategoria(CategoriaPostre categoriaPostre);

    List<Postre> buscarPorExistenciasYPrecio(
            BigDecimal precioMinimo,
            BigDecimal precioMaximo
    );    
}
