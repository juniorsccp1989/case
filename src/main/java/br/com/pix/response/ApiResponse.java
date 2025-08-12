package br.com.pix.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private LocalDateTime timestamp;
    private int statusCode;
    private String status;
    private String mensagem;
    private T dados;

    public ApiResponse(HttpStatus httpStatus, String mensagem, T dados) {
        this.timestamp = LocalDateTime.now();
        this.statusCode = httpStatus.value();
        this.status = httpStatus.getReasonPhrase();
        this.mensagem = mensagem;
        this.dados = dados;
    }

    public ApiResponse(HttpStatus httpStatus, T dados) {
        this(httpStatus, null, dados);
    }

    // Getters e setters

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getStatus() {
        return status;
    }

    public String getMensagem() {
        return mensagem;
    }

    public T getDados() {
        return dados;
    }
}


