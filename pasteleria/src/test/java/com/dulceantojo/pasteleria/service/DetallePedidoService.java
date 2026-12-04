
package com.dulceantojo.pasteleria.service;

import com.dulceantojo.pasteleria.domain.DetallePedido;
import com.dulceantojo.pasteleria.domain.Pedido;
import java.util.List;
import java.util.Optional;


public interface DetallePedidoService {
    
    List<DetallePedido> getDetalles();

    Optional<DetallePedido> getDetalle(Integer idDetalle);

    List<DetallePedido> getDetallesPorPedido(Pedido pedido);

    void save(DetallePedido detallePedido);

    void delete(Integer idDetalle);    
}
