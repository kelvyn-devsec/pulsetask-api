package kelvyn.dev.pulsetask_api.core.exception.custom;

import org.springframework.http.HttpStatus;

import kelvyn.dev.pulsetask_api.core.exception.ApiException;

public class InvalidInputException extends ApiException{
    public InvalidInputException(String message){
        super(message, HttpStatus.CONFLICT);
    }
}
