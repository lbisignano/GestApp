package it.sabanet.exception.handler;

import lombok.AllArgsConstructor;

import java.time.Instant;

@AllArgsConstructor
public class ApiError {
    Instant timestamp;
    int status;
    String error;
    String message;
}
