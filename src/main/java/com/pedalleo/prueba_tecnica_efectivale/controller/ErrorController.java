package com.pedalleo.prueba_tecnica_efectivale.controller;

import com.pedalleo.prueba_tecnica_efectivale.model.dto.response.ApiResponseDto;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.InvalidDataAccessResourceUsageException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;

// Centralized exception handler
@RestControllerAdvice
public class ErrorController {

    // Handles validation errors thrown when request body contains invalid fields
    // Example: blank name, null required field, value outside allowed range
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseDto<Object>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex) {

        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .orElse("La solicitud contiene datos inválidos.");

        ApiResponseDto<Object> response = ApiResponseDto.builder()
                .success(false)
                .message(errorMessage)
                .data(null)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // Handles validation errors thrown on request parameters
    // or method level constraints such as @Positive or @NotNull
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponseDto<Object>> handleConstraintViolationException(
            ConstraintViolationException ex) {

        String errorMessage = ex.getConstraintViolations()
                .stream()
                .findFirst()
                .map(ConstraintViolation::getMessage)
                .orElse("La solicitud contiene parámetros inválidos.");

        ApiResponseDto<Object> response = ApiResponseDto.builder()
                .success(false)
                .message(errorMessage)
                .data(null)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // Handles custom validations thrown manually
    // from the service or controller layer
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponseDto<Object>> handleIllegalArgumentException(
            IllegalArgumentException ex) {

        ApiResponseDto<Object> response = ApiResponseDto.builder()
                .success(false)
                .message(ex.getMessage())
                .data(null)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // Handles database integrity errores such as foreign key violations,
    // duplicate keys, etc
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponseDto<Object>> handleDataIntegrityViolationException(
            DataIntegrityViolationException ex) {

        ApiResponseDto<Object> response = ApiResponseDto.builder()
                .success(false)
                .message("No fue posible completar la operación por una restricción de integridad en la base de datos.")
                .data(null)
                .build();

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    // Handles invalid database usage such as malformed QSL,
    // wrong procedure names or incorrect query execution
    @ExceptionHandler(InvalidDataAccessResourceUsageException.class)
    public ResponseEntity<ApiResponseDto<Object>> handleInvalidDataAccessResourceUsageException(
            InvalidDataAccessResourceUsageException ex) {

        ApiResponseDto<Object> response = ApiResponseDto.builder()
                .success(false)
                .message("Ocurrió un error al ejecutar la operación contra la base de datos.")
                .data(null)
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    @ExceptionHandler(org.springframework.orm.jpa.JpaSystemException.class)
    public ResponseEntity<ApiResponseDto<Object>> handleJpaSystemException(
            org.springframework.orm.jpa.JpaSystemException ex) {

        ApiResponseDto<Object> response = ApiResponseDto.builder()
                .success(false)
                .message("Ocurrió un error al procesar la operación en la base de datos.")
                .data(null)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // Handles any unexpected exception not covered above
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseDto<Object>> handleGenericException(Exception ex) {

        ApiResponseDto<Object> response = ApiResponseDto.builder()
                .success(false)
                .message("Ocurrió un error interno en el servidor.")
                .data(null)
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

}
