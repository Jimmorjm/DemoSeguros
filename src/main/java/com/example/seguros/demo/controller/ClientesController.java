package com.example.seguros.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.seguros.demo.requestdto.ValidaCllientesSeguroRequestDto;
import com.example.seguros.demo.responsedto.ValidaSeguroResponseDto;
import com.example.seguros.demo.service.ClientesServices;

@RestController
@RequestMapping("demo-clientes-valida")
public class ClientesController {


	@Autowired
	private ClientesServices clientesServices;

	@PostMapping
	public ResponseEntity<ValidaSeguroResponseDto> validaClienteSeguro(@RequestBody ValidaCllientesSeguroRequestDto cliente){
		return ResponseEntity.ok(clientesServices.validaClienteSeguro(cliente));
	}

}
