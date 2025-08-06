package com.trithesh.products1.controllerAdvice;


import com.trithesh.products1.dto.ErrorDto;
import com.trithesh.products1.exception.ProductNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

@org.springframework.web.bind.annotation.ControllerAdvice
public class ControllerAdvice {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorDto> handleProductNotFoundException(ProductNotFoundException e) {
        ErrorDto errorDto = new ErrorDto();
        errorDto.setErrorCode("404");
        errorDto.setErrorMsg("Product Not Found");
        return ResponseEntity.badRequest().body(errorDto);
    }
}
