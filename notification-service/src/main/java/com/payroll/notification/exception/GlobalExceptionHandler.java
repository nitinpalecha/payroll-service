package com.payroll.notification.exception;
import feign.FeignException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.stream.Collectors;
@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(ResourceNotFoundException.class)
  ResponseEntity<ApiError> notFound(ResourceNotFoundException ex, HttpServletRequest req) { return error(HttpStatus.NOT_FOUND, ex.getMessage(), req); }
  @ExceptionHandler(DuplicateResourceException.class)
  ResponseEntity<ApiError> duplicate(DuplicateResourceException ex, HttpServletRequest req) { return error(HttpStatus.CONFLICT, ex.getMessage(), req); }
  @ExceptionHandler({ValidationException.class, ConstraintViolationException.class})
  ResponseEntity<ApiError> validation(RuntimeException ex, HttpServletRequest req) { return error(HttpStatus.BAD_REQUEST, ex.getMessage(), req); }
  @ExceptionHandler(MethodArgumentNotValidException.class)
  ResponseEntity<ApiError> invalid(MethodArgumentNotValidException ex, HttpServletRequest req) {
    String message = ex.getBindingResult().getFieldErrors().stream().map(e -> e.getField() + ": " + e.getDefaultMessage()).collect(Collectors.joining("; "));
    return error(HttpStatus.BAD_REQUEST, message, req);
  }
  @ExceptionHandler(FeignException.class)
  ResponseEntity<ApiError> feign(FeignException ex, HttpServletRequest req) { return error(HttpStatus.BAD_GATEWAY, "Downstream service error: " + ex.getMessage(), req); }
  @ExceptionHandler(Exception.class)
  ResponseEntity<ApiError> generic(Exception ex, HttpServletRequest req) { return error(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(), req); }
  private ResponseEntity<ApiError> error(HttpStatus status, String message, HttpServletRequest req) {
    return ResponseEntity.status(status).body(new ApiError(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message, req.getRequestURI()));
  }
}
