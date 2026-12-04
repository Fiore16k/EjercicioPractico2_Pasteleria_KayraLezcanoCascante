package com.dulceantojo.pasteleria.service.impl;

import com.dulceantojo.pasteleria.domain.DetallePedido;
import com.dulceantojo.pasteleria.domain.Pedido;
import com.dulceantojo.pasteleria.domain.Postre;
import com.dulceantojo.pasteleria.domain.Usuario;
import com.dulceantojo.pasteleria.repository.PedidoRepository;
import com.dulceantojo.pasteleria.repository.PostreRepository;
import com.dulceantojo.pasteleria.service.PedidoService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PostreRepository postreRepository;

    public PedidoServiceImpl(PedidoRepository pedidoRepository,
                             PostreRepository postreRepository) {
        this.pedidoRepository = pedidoRepository;
        this.postreRepository = postreRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pedido> getPedidos() {
        return pedidoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Pedido> getPedido(Integer idPedido) {
        return pedidoRepository.findById(idPedido);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pedido> getPedidosPorUsuario(Usuario usuario) {
        return pedidoRepository.findByUsuario(usuario);
    }

    @Override
    @Transactional
    public void save(Pedido pedido) {
        pedidoRepository.save(pedido);
    }

    @Override
    @Transactional
    public void delete(Integer idPedido) {
        pedidoRepository.deleteById(idPedido);
    }

    @Transactional
    public void registrarPedido(Pedido pedido) {

        for (DetallePedido detalle : pedido.getDetalles()) {

            Postre postre = detalle.getPostre();

            if (detalle.getCantidad() <= 0
                    || postre.getExistencias() < detalle.getCantidad()) {
                throw new IllegalArgumentException(
                        "No hay existencias suficientes para este postre."
                );
            }

            detalle.setPrecioHistorico(postre.getPrecio());

            postre.setExistencias(
                    postre.getExistencias() - detalle.getCantidad()
            );

            postreRepository.save(postre);
            detalle.setPedido(pedido);
        }

        pedidoRepository.save(pedido);
    }    
}
