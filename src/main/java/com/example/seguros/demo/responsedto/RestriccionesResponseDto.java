package com.example.seguros.demo.responsedto;

import java.util.List;

public record RestriccionesResponseDto(Integer edadMinima, Integer edadMaxima, List<Integer> generos) {

}
