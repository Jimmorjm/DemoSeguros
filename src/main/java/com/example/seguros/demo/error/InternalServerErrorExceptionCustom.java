package com.example.seguros.demo.error;

public class InternalServerErrorExceptionCustom extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public InternalServerErrorExceptionCustom(String message) {
		super(message);
	}
}
