package com.example.seguros.demo.responsedto;

import java.math.BigDecimal;
import java.util.List;

public record SegurosResponseDto(Integer idSeguro, String nombre, String descripcion, BigDecimal monto, List<String> beneficios, RestriccionesResponseDto restricciones) {

}
