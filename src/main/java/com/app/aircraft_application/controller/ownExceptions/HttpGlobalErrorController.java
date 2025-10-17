package com.app.aircraft_application.controller.ownExceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class HttpGlobalErrorController extends ResponseEntityExceptionHandler {

    @ExceptionHandler(CityNameNotFound.class)
    public ResponseEntity<Object> handleCityNameNotFound(CityNameNotFound ex) {
        return new ResponseEntity<>("City Name Not Found", HttpStatus.NOT_FOUND);
    }
}
