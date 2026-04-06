package com.product.exception;

import com.product.dto.ExceptionResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(CategoryAlreadyExistException.class)
    public ResponseEntity<ExceptionResponseDto> categoryAlreadyExistException(CategoryAlreadyExistException e, WebRequest request) {
        ExceptionResponseDto exceptionResponseDto = new ExceptionResponseDto();
        exceptionResponseDto.setApiPath(request.getDescription(false));
        exceptionResponseDto.setStatus(HttpStatus.CONFLICT);
        exceptionResponseDto.setErrorMessage(e.getMessage());
        exceptionResponseDto.setErrorTime(LocalDateTime.now());
        return new ResponseEntity<ExceptionResponseDto>(exceptionResponseDto,HttpStatus.CONFLICT);
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ExceptionResponseDto> categoryNotFoundException(CategoryNotFoundException e,WebRequest request) {
        ExceptionResponseDto exceptionResponseDto = new ExceptionResponseDto();
        exceptionResponseDto.setApiPath(request.getDescription(false));
        exceptionResponseDto.setStatus(HttpStatus.NOT_FOUND);
        exceptionResponseDto.setErrorMessage(e.getMessage());
        exceptionResponseDto.setErrorTime(LocalDateTime.now());
        return new ResponseEntity<ExceptionResponseDto>(exceptionResponseDto,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ExceptionResponseDto> productNotFoundException(ProductNotFoundException e,WebRequest request ) {
        ExceptionResponseDto exceptionResponseDto = new ExceptionResponseDto();
        exceptionResponseDto.setApiPath(request.getDescription(false));
        exceptionResponseDto.setStatus(HttpStatus.NOT_FOUND);
        exceptionResponseDto.setErrorMessage(e.getMessage());
        exceptionResponseDto.setErrorTime(LocalDateTime.now());
        return new ResponseEntity<ExceptionResponseDto>(exceptionResponseDto,HttpStatus.NOT_FOUND);

    }
    @ExceptionHandler(ProductAlreadyExistException.class)
    public ResponseEntity<ExceptionResponseDto> productAlreadyExistException(ProductAlreadyExistException e,WebRequest request) {
        ExceptionResponseDto exceptionResponseDto = new ExceptionResponseDto();
        exceptionResponseDto.setApiPath(request.getDescription(false));
        exceptionResponseDto.setStatus(HttpStatus.CONFLICT);
        exceptionResponseDto.setErrorMessage(e.getMessage());
        exceptionResponseDto.setErrorTime(LocalDateTime.now());
        return new ResponseEntity<ExceptionResponseDto>(exceptionResponseDto,HttpStatus.CONFLICT);
    }

    public ResponseEntity<ExceptionResponseDto> handelGlobalException(WebRequest  request){
        ExceptionResponseDto  exceptionResponseDto = new ExceptionResponseDto();
        exceptionResponseDto.setApiPath(request.getDescription(false));
        exceptionResponseDto.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        exceptionResponseDto.setErrorMessage("Internal Server Error");
        exceptionResponseDto.setErrorTime(LocalDateTime.now());
        return new ResponseEntity<>(exceptionResponseDto,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
