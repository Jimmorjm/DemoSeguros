package com.example.seguros.demo.error;

public class BadRequestExceptionCustom extends RuntimeException{

	private static final long serialVersionUID = 1L;

	public BadRequestExceptionCustom(String message) {
		super(message);
	}

}
