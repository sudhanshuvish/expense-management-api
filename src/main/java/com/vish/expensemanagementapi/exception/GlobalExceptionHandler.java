package com.vish.expensemanagementapi.exception;

import com.vish.expensemanagementapi.dto.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ExpenseNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleExpenseNotfound(ExpenseNotFoundException e){
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(
                404,
                LocalDateTime.now(),
                e.getLocalizedMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDTO);
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleCategoryNotFound(CategoryNotFoundException e){
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(
                404,
                LocalDateTime.now(),
                e.getLocalizedMessage()

        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDTO);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleMethodNotValid(MethodArgumentNotValidException e){
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().
                forEach(error -> errors.put(
                        error.getField(), error.getDefaultMessage()
                ));
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();
        errorResponseDTO.setStatus(400);
        errorResponseDTO.setMessage("Validation Failed");
        errorResponseDTO.setTimestamp(LocalDateTime.now());
        errorResponseDTO.setErrors(errors);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDTO);

    }
}
