package com.example.seguros.demo.error;

import java.time.Instant;

public record ErrorResponseCustom(int status, String error, String message, Instant timestamp) {}
