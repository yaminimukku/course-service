
package com.example.courseservice.exception;
import org.springframework.web.bind.annotation.*;import org.springframework.http.*;
import com.example.courseservice.dto.ErrorResponse;
@RestControllerAdvice
public class GlobalExceptionHandler{
@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<ErrorResponse> handle(ResourceNotFoundException e){return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(e.getMessage()));}
}
