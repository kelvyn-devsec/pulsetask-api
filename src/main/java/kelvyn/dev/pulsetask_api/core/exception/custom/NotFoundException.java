package kelvyn.dev.pulsetask_api.core.exception.custom;

import org.springframework.http.HttpStatus;

import kelvyn.dev.pulsetask_api.core.exception.ApiException;

public class NotFoundException extends ApiException {
    public NotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
