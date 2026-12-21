package it.sabanet.exception.handler;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class ApiError {
    Instant timestamp;
    int status;
    String error;
    String message;
}
