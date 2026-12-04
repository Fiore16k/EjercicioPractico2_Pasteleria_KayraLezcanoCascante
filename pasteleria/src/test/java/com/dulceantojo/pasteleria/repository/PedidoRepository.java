package com.dulceantojo.pasteleria.repository;

import com.dulceantojo.pasteleria.domain.Usuario;
import com.dulceantojo.pasteleria.domain.Pedido;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
    List<Pedido> findByUsuario(Usuario usuario);
}
