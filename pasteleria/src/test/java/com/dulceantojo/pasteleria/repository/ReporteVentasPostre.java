package com.dulceantojo.pasteleria.repository;

import java.math.BigDecimal;

public interface ReporteVentasPostre {
    String getNombrePostre();
    Integer getUnidadesVendidas();
    BigDecimal getMontoTotal();    
}
