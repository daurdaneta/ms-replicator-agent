package org.example.controller;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@Component
@RestControllerAdvice
@Slf4j
public class ControllerAdvice {
  @ResponseStatus(value = HttpStatus.NOT_FOUND)
  @ExceptionHandler(value = NoResourceFoundException.class)
  public String notFoundException() {
    return "404 not found";
  }

  @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
  @ExceptionHandler(value = Exception.class)
  public String internalException(Exception ex) {
    log.error("Exception advicer", ex);
    return "500 internal server error";
  }
}
