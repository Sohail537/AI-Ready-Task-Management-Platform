package com.taskmanager.exception;

import com.taskmanager.dto.ErrorResponseDto;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ErrorResponseDto> handleNotFound(
                        ResourceNotFoundException ex,
                        HttpServletRequest request) {

                ErrorResponseDto error = new ErrorResponseDto(
                                LocalDateTime.now(),
                                404,
                                "Not Found",
                                ex.getMessage(),
                                request.getRequestURI());

                return ResponseEntity
                                .status(HttpStatus.NOT_FOUND)
                                .body(error);
        }

        @ExceptionHandler(EmailAlreadyExistsException.class)
        public ResponseEntity<ErrorResponseDto> handleEmailAlreadyExists(
                        EmailAlreadyExistsException ex,
                        HttpServletRequest request) {

                ErrorResponseDto error = new ErrorResponseDto(
                                LocalDateTime.now(),
                                409,
                                "Conflict",
                                ex.getMessage(),
                                request.getRequestURI());

                return ResponseEntity
                                .status(HttpStatus.CONFLICT)
                                .body(error);
        }
        
        @ExceptionHandler(UsernameNotFoundException.class)
        public ResponseEntity<ErrorResponseDto> handleUsernameNotFound(
                        UsernameNotFoundException ex,
                        HttpServletRequest request) {

                ErrorResponseDto error = new ErrorResponseDto(
                                LocalDateTime.now(),
                                404,
                                "Not Found",
                                ex.getMessage(),
                                request.getRequestURI());

                return ResponseEntity
                                .status(HttpStatus.NOT_FOUND)
                                .body(error);
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ErrorResponseDto> handleValidationErrors(
                        MethodArgumentNotValidException ex,
                        HttpServletRequest request) {

                String message = ex.getBindingResult()
                                .getFieldErrors()
                                .stream()
                                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                                .collect(Collectors.joining(", "));

                ErrorResponseDto error = new ErrorResponseDto(
                                LocalDateTime.now(),
                                400,
                                "Bad Request",
                                message,
                                request.getRequestURI());

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(error);
        }

        @ExceptionHandler(HttpMessageNotReadableException.class)
        public ResponseEntity<ErrorResponseDto> handleInvalidRequestBody(
                        HttpMessageNotReadableException ex,
                        HttpServletRequest request) {

                ErrorResponseDto error = new ErrorResponseDto(
                                LocalDateTime.now(),
                                400,
                                "Bad Request",
                                "Invalid request body or data format",
                                request.getRequestURI());

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(error);
        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<ErrorResponseDto> handleGeneralException(
                        Exception ex,
                        HttpServletRequest request) {

                ErrorResponseDto error = new ErrorResponseDto(
                                LocalDateTime.now(),
                                500,
                                "Internal Server Error",
                                "An unexpected error occurred",
                                request.getRequestURI());

                return ResponseEntity
                                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(error);
        }

        @ExceptionHandler(MethodArgumentTypeMismatchException.class)
        public ResponseEntity<ErrorResponseDto> handleTypeMismatch(
                        MethodArgumentTypeMismatchException ex,
                        HttpServletRequest request) {

                ErrorResponseDto error = new ErrorResponseDto(
                                LocalDateTime.now(),
                                400,
                                "Bad Request",
                                "Invalid value for parameter: " + ex.getName(),
                                request.getRequestURI());

                return ResponseEntity.badRequest().body(error);
        }

        @ExceptionHandler(ResponseStatusException.class)
        public ResponseEntity<ErrorResponseDto> handleResponseStatus(
                        ResponseStatusException ex,
                        HttpServletRequest request) {

                int status = ex.getStatusCode().value();

                ErrorResponseDto error = new ErrorResponseDto(
                                LocalDateTime.now(),
                                status,
                                "Bad Request",
                                ex.getReason() != null ? ex.getReason() : "Invalid request",
                                request.getRequestURI());

                return ResponseEntity.status(status).body(error);
        }
}