
package com.dulceantojo.pasteleria.service;

import com.dulceantojo.pasteleria.domain.Pedido;
import com.dulceantojo.pasteleria.domain.Usuario;
import java.util.List;
import java.util.Optional;

public interface PedidoService {
    
    List<Pedido> getPedidos();

    Optional<Pedido> getPedido(Integer idPedido);

    List<Pedido> getPedidosPorUsuario(Usuario usuario);

    void save(Pedido pedido);

    void delete(Integer idPedido);
}
