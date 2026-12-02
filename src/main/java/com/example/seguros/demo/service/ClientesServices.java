package com.example.seguros.demo.service;

import com.example.seguros.demo.requestdto.ValidaCllientesSeguroRequestDto;
import com.example.seguros.demo.responsedto.ValidaSeguroResponseDto;

public interface ClientesServices {

	ValidaSeguroResponseDto validaClienteSeguro(ValidaCllientesSeguroRequestDto cliente);

}
