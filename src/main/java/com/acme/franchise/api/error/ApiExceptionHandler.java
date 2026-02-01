package com.acme.franchise.api.error;

import com.acme.franchise.domain.exception.BadRequestException;
import com.acme.franchise.domain.exception.ConflictException;
import com.acme.franchise.domain.exception.NotFoundException;
import java.time.Instant;
import java.util.Map;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import reactor.core.publisher.Mono;

@RestControllerAdvice
@Order(-2)
public class ApiExceptionHandler {

  @ExceptionHandler(NotFoundException.class)
  public Mono<ResponseEntity<ProblemDetail>> handleNotFound(NotFoundException ex) {
    return Mono.just(response(HttpStatus.NOT_FOUND, ex.getMessage()));
  }

  @ExceptionHandler(ConflictException.class)
  public Mono<ResponseEntity<ProblemDetail>> handleConflict(ConflictException ex) {
    return Mono.just(response(HttpStatus.CONFLICT, ex.getMessage()));
  }

  @ExceptionHandler(BadRequestException.class)
  public Mono<ResponseEntity<ProblemDetail>> handleBadRequest(BadRequestException ex) {
    return Mono.just(response(HttpStatus.BAD_REQUEST, ex.getMessage()));
  }

  
  @ExceptionHandler(DuplicateKeyException.class)
  public Mono<ResponseEntity<ProblemDetail>> handleDuplicateKey(DuplicateKeyException ex) {
    return Mono.just(response(HttpStatus.CONFLICT, "Resource already exists"));
  }

@ExceptionHandler(WebExchangeBindException.class)
  public Mono<ResponseEntity<ProblemDetail>> handleValidation(WebExchangeBindException ex) {
    ProblemDetail pd = problem(HttpStatus.BAD_REQUEST, "Validation failed");
    pd.setProperty("errors", ex.getFieldErrors().stream()
        .map(err -> Map.of(
            "field", err.getField(),
            "message", err.getDefaultMessage()
        )).toList());
    return Mono.just(ResponseEntity.status(HttpStatus.BAD_REQUEST).body(pd));
  }

  @ExceptionHandler(Exception.class)
  public Mono<ResponseEntity<ProblemDetail>> handleGeneric(Exception ex) {
    ProblemDetail pd = problem(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error");
    return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(pd));
  }

  private static ResponseEntity<ProblemDetail> response(HttpStatus status, String detail) {
    return ResponseEntity.status(status).body(problem(status, detail));
  }

  private static ProblemDetail problem(HttpStatus status, String detail) {
    ProblemDetail pd = ProblemDetail.forStatusAndDetail(status, detail);
    pd.setTitle(status.getReasonPhrase());
    pd.setProperty("timestamp", Instant.now().toString());
    return pd;
  }
}
