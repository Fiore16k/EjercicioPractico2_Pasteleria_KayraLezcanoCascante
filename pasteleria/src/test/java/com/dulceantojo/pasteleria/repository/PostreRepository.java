package com.dulceantojo.pasteleria.repository;

import com.dulceantojo.pasteleria.domain.Postre;
import com.dulceantojo.pasteleria.domain.CategoriaPostre;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PostreRepository extends JpaRepository<Postre, Integer> {
    //postres activos de una categoría, ordenados por nombre
    List<Postre> findByActivoTrueAndCategoriaPostreOrderByNombreAsc(CategoriaPostre categoriaPostre);

    //postres con existencias y dentro de un rango de precios
    @Query("SELECT p FROM Postre p WHERE p.existencias > 0 AND p.precio BETWEEN :precioMinimo AND :precioMaximo")
    List<Postre> buscarPorExistenciasYPrecio(
            @Param("precioMinimo") BigDecimal precioMinimo,
            @Param("precioMaximo") BigDecimal precioMaximo
    );
    
    List<Postre> findByActivoTrue();
}
