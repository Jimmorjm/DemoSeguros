package com.example.seguros.demo.service;

import java.util.List;

import com.example.seguros.demo.responsedto.SegurosResponseDto;

public interface SegurosService {

	List<SegurosResponseDto> getSegurosFilter(String idSeguro);

}
