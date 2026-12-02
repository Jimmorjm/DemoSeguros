package com.example.seguros.demo.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.seguros.demo.entity.BeneficiosEntity;
import com.example.seguros.demo.entity.RestriccionesEntity;
import com.example.seguros.demo.entity.SegurosEntity;
import com.example.seguros.demo.error.BadRequestExceptionCustom;
import com.example.seguros.demo.error.NotFoundExceptionCustom;
import com.example.seguros.demo.repository.BeneficiosRepository;
import com.example.seguros.demo.repository.RestriccionesRepository;
import com.example.seguros.demo.repository.SegurosRespository;
import com.example.seguros.demo.responsedto.RestriccionesResponseDto;
import com.example.seguros.demo.responsedto.SegurosResponseDto;
import com.example.seguros.demo.service.SegurosService;

@Service
public class SegurosServiceImpl implements SegurosService {

	@Autowired
	private SegurosRespository segurosRespository;
	@Autowired
	private BeneficiosRepository beneficiosRepository;
	@Autowired
	private RestriccionesRepository restriccionesRepository;

	@Override
	public List<SegurosResponseDto> getSegurosFilter(String idSeguro) {
		List<SegurosResponseDto> lstReturn = new ArrayList<>();
		Integer id = null;
		if (idSeguro == null || idSeguro.isEmpty()) {
			idSeguro = "0";
		}
		try {
			id = Integer.valueOf(idSeguro);
		} catch (Exception e) {
			throw new BadRequestExceptionCustom(
					"El identificador enviado es incorrecto. verifique y vuelva a intentarlo");
		}
		if (id > 0) {
			SegurosEntity seguro = segurosRespository.findById(id).orElse(null);
			if (seguro == null) {
				throw new NotFoundExceptionCustom(
						"No se encontro informacion relacionada al identificador enviado, valide y vuelva a intentar");
			}
			lstReturn.add(getSeguroResponse(seguro));
		} else {
			List<SegurosEntity> lstSeguros = segurosRespository.findAll();
			lstReturn = lstSeguros.stream().map(seg -> getSeguroResponse(seg)).toList();
		}
		return lstReturn;
	}

	public SegurosResponseDto getSeguroResponse(SegurosEntity seguro) {
		List<BeneficiosEntity> lstBeneficios = beneficiosRepository.findByIdSeguro(seguro.getIdSeguro());
		RestriccionesEntity restriccion = restriccionesRepository.findByIdSeguro(seguro.getIdSeguro()).orElse(null);

		return new SegurosResponseDto(seguro.getIdSeguro(), seguro.getNombre(), seguro.getDescripcion(),
				seguro.getCosto(), lstBeneficios.stream().map(be -> be.getDescripcion()).toList(),
				new RestriccionesResponseDto(restriccion.getEdadMinima(), restriccion.getEdadMaxima(),
						restriccion.getGeneros().stream().map(res -> res.getGenero().getIdGenero()).toList()));
	}
}
