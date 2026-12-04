package com.dulceantojo.pasteleria.repository;

import com.dulceantojo.pasteleria.domain.Pedido;
import com.dulceantojo.pasteleria.domain.DetallePedido;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Integer> {
    //reporte de ventas agrupado por postre
    @Query(value = """
            SELECT p.nombre AS nombrePostre,
                   SUM(dp.cantidad) AS unidadesVendidas,
                   SUM(dp.cantidad * dp.precio_historico) AS montoTotal
            FROM detalle_pedido dp
            INNER JOIN postre p ON dp.id_postre = p.id_postre
            INNER JOIN pedido pe ON dp.id_pedido = pe.id_pedido
            WHERE pe.estado = 'Pagado'
            GROUP BY p.id_postre, p.nombre
            ORDER BY p.nombre
            """, nativeQuery = true)
    List<ReporteVentasPostre> obtenerReporteVentasPorPostre();
    
    List<DetallePedido> findByPedido(Pedido pedido); 
}
