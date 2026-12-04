
package com.dulceantojo.pasteleria.service.impl;

import com.dulceantojo.pasteleria.domain.DetallePedido;
import com.dulceantojo.pasteleria.domain.Pedido;
import com.dulceantojo.pasteleria.repository.DetallePedidoRepository;
import com.dulceantojo.pasteleria.service.DetallePedidoService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DetallePedidoServiceImpl implements DetallePedidoService {

    private final DetallePedidoRepository detallePedidoRepository;

    public DetallePedidoServiceImpl(
            DetallePedidoRepository detallePedidoRepository) {
        this.detallePedidoRepository = detallePedidoRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DetallePedido> getDetalles() {
        return detallePedidoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DetallePedido> getDetalle(Integer idDetalle) {
        return detallePedidoRepository.findById(idDetalle);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DetallePedido> getDetallesPorPedido(Pedido pedido) {
        return detallePedidoRepository.findByPedido(pedido);
    }

    @Override
    @Transactional
    public void save(DetallePedido detallePedido) {
        detallePedidoRepository.save(detallePedido);
    }

    @Override
    @Transactional
    public void delete(Integer idDetalle) {
        detallePedidoRepository.deleteById(idDetalle);
    }
}
