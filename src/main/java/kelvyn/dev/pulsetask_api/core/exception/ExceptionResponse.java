package kelvyn.dev.pulsetask_api.core.exception;

import java.time.Instant;

import org.springframework.http.HttpStatus;

public record ExceptionResponse(
    Integer statusCode,
    String message,
    String error,
    Instant timestamp
) {
    public static ExceptionResponse of(HttpStatus status, String message) {
        return new ExceptionResponse(
            status.value(),
            message,
            status.getReasonPhrase(),
            Instant.now()
        );
    }
}
