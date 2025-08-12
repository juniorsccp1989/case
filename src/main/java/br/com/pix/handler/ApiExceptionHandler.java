package br.com.pix.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import br.com.pix.exception.ValidacaoException;
import br.com.pix.response.ApiResponse;
import jakarta.persistence.EntityNotFoundException;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFound(EntityNotFoundException ex) {
        ApiResponse<Object> resposta = new ApiResponse<>(
            HttpStatus.NOT_FOUND,
            "Recurso não encontrado.",
            ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resposta);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Object>> handleIllegalArgument(IllegalArgumentException ex) {
        ApiResponse<Object> resposta = new ApiResponse<>(
        	HttpStatus.BAD_REQUEST,
            "Requisição inválida.",
            ex.getMessage()
        );
        return ResponseEntity.badRequest().body(resposta);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeral(Exception ex) {
        ApiResponse<Object> resposta = new ApiResponse<>(
        	HttpStatus.INTERNAL_SERVER_ERROR,
            "Erro interno do servidor.",
            ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resposta);
    }
    
    @ExceptionHandler(ValidacaoException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFound(ValidacaoException ex) {
        ApiResponse<Object> resposta = new ApiResponse<>(
            HttpStatus.NOT_FOUND,
            "Recurso não encontrado.",
            ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resposta);
    }
}

