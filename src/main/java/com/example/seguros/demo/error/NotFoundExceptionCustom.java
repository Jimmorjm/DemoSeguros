package com.example.seguros.demo.error;

public class NotFoundExceptionCustom extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public NotFoundExceptionCustom(String message) {
		super(message);
	}
}
