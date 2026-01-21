package com.example.webdevelopmentapipradipta.handler;

import com.example.webdevelopmentapipradipta.dtos.response.BaseResponseDTO;
import com.example.webdevelopmentapipradipta.exceptions.BadRequestException;
import com.example.webdevelopmentapipradipta.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.example.webdevelopmentapipradipta.constants.OrderConstant.STATUS_FAILED;
import static com.example.webdevelopmentapipradipta.constants.OrderConstant.STATUS_FAILED_GLOBAL;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<BaseResponseDTO<Void>> handleNotFound(ResourceNotFoundException ex) {
        return new ResponseEntity<>(
                BaseResponseDTO.<Void>builder()
                        .status(STATUS_FAILED)
                        .message(ex.getMessage())
                        .code(HttpStatus.NOT_FOUND.value())
                        .build(),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<BaseResponseDTO<Void>> handleBadRequest(BadRequestException ex) {
        return new ResponseEntity<>(
                BaseResponseDTO.<Void>builder()
                        .status(STATUS_FAILED)
                        .message(ex.getMessage())
                        .code(HttpStatus.BAD_REQUEST.value())
                        .build(),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<BaseResponseDTO<Void>> handleIllegalState(IllegalStateException ex) {
        return new ResponseEntity<>(
                BaseResponseDTO.<Void>builder()
                        .status(STATUS_FAILED)
                        .message(ex.getMessage())
                        .code(HttpStatus.CONFLICT.value())
                        .build(),
                HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponseDTO<Void>> handleGeneral(Exception ex) {
        return new ResponseEntity<>(
                BaseResponseDTO.<Void>builder()
                        .status(STATUS_FAILED)
                        .message(STATUS_FAILED_GLOBAL)
                        .code(HttpStatus.INTERNAL_SERVER_ERROR.value())
                        .build(),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}