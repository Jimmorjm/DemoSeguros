package com.example.seguros.demo.service.impl;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.seguros.demo.entity.GenerosEntity;
import com.example.seguros.demo.error.BadRequestExceptionCustom;
import com.example.seguros.demo.error.InternalServerErrorExceptionCustom;
import com.example.seguros.demo.repository.GenerosRepository;
import com.example.seguros.demo.requestdto.ValidaCllientesSeguroRequestDto;
import com.example.seguros.demo.responsedto.ClienteResponseDto;
import com.example.seguros.demo.responsedto.SegurosResponseDto;
import com.example.seguros.demo.responsedto.ValidaSeguroResponseDto;
import com.example.seguros.demo.service.ClientesServices;

@Service
public class ClientesServiceImpl implements ClientesServices {

	@Autowired
	private SegurosServiceImpl segurosService;

	@Autowired
	private GenerosRepository generosRepository;

	@Override
	public ValidaSeguroResponseDto validaClienteSeguro(ValidaCllientesSeguroRequestDto cliente) {

		List<SegurosResponseDto> lstSeguro = segurosService.getSegurosFilter(cliente.idSeguro().toString());
		SegurosResponseDto seguroDto = lstSeguro.get(0);
		validaGenero(seguroDto, cliente.cliente().genero());
		validaRestricciones(cliente.cliente().fechaNacimiento(), seguroDto.restricciones().edadMinima(), seguroDto.restricciones().edadMaxima());
		ValidaSeguroResponseDto dto = new ValidaSeguroResponseDto("El cliente es apto para contratar el seguro",
				seguroDto, new ClienteResponseDto(cliente.cliente().nombre(), cliente.cliente().direccion(),
						cliente.cliente().fechaNacimiento(), cliente.cliente().genero()));
		return dto;
	}

	public void validaRestricciones(String fechaNacimiento, Integer edadMinima, Integer edadMaxima) {
		Integer edad = 0;
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			edad = calcularEdad(sdf.parse(fechaNacimiento));
		} catch (Exception e) {
			throw new InternalServerErrorExceptionCustom(e.getMessage());
		}

		if (!(edad > edadMinima && edad < edadMaxima)) {
			throw new BadRequestExceptionCustom(
					"El cliente no cuenta con la edad requerida para el seguro seleccionado");
		}

	}

	public void validaGenero(SegurosResponseDto seguroDto, String genero) {
		List<GenerosEntity> lstGeneros = seguroDto.restricciones().generos().stream()
				.map(gen -> generosRepository.findById(gen).orElse(null)).toList();

		lstGeneros = lstGeneros.stream().filter(gen -> gen.getNombre().equals(genero)
				|| gen.getAbreviatura().equals(genero)).toList();

		if (lstGeneros == null || lstGeneros.isEmpty()) {
			throw new BadRequestExceptionCustom("El genero enviado no esta disponible para el seguro seleccionado");
		}
	}

	public static int calcularEdad(Date fechaNacimiento) {
		if (fechaNacimiento == null) {
			throw new IllegalArgumentException("La fecha no puede ser nula.");
		}
		LocalDate nacimiento = fechaNacimiento.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		LocalDate hoy = LocalDate.now();
		if (nacimiento.isAfter(hoy)) {
			throw new IllegalArgumentException("La fecha de nacimiento no puede ser futura.");
		}
		return Period.between(nacimiento, hoy).getYears();
	}

}
