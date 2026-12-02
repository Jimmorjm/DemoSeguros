package com.example.seguros.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.seguros.demo.responsedto.SegurosResponseDto;
import com.example.seguros.demo.service.SegurosService;

@RestController
@RequestMapping("demo-seguros-consulta")
public class SegurosController {


	@Autowired
	private SegurosService segurosService;
	@GetMapping
	public ResponseEntity<List<SegurosResponseDto>> getSegurosById(@RequestParam String idSeguro){
		return ResponseEntity.ok(segurosService.getSegurosFilter(idSeguro));

	}

}
