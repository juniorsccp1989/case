package br.com.pix.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public interface ApiResource {

    default <T> ResponseEntity<ApiResponse<T>> retornarResponsePadrao(
            final HttpStatus httpStatus,
            final String mensagem,
            final T dados
    ) {
        return ResponseEntity
                .status(httpStatus.value())
                .body(new ApiResponse<>(httpStatus, mensagem, dados));
    }

    /*
     * HTTP 200
     */
    default <T> ResponseEntity<ApiResponse<T>> retornarSucessoPadrao(final T dados) {
        return retornarResponsePadrao(HttpStatus.OK, null, dados);
    }

    /*
     * HTTP 204
     */
    default <T> ResponseEntity<ApiResponse<T>> retornarSemConteudoPadrao() {
        return retornarResponsePadrao(HttpStatus.NO_CONTENT, null, null);
    }

    /*
     * Erro genérico
     */
    default <T> ResponseEntity<ApiResponse<T>> retornarErroPadrao(HttpStatus status, String mensagemErro) {
        return retornarResponsePadrao(status, mensagemErro, null);
    }

    /*
     * HTTP 400
     */
    default <T> ResponseEntity<ApiResponse<T>> retornarErroBadRequest(String mensagemErro) {
        return retornarErroPadrao(HttpStatus.BAD_REQUEST, mensagemErro);
    }

    /*
     * HTTP 500
     */
    default <T> ResponseEntity<ApiResponse<T>> retornarErroInterno(String mensagemErro) {
        return retornarErroPadrao(HttpStatus.INTERNAL_SERVER_ERROR, mensagemErro);
    }
    
    /*
     * HTTP 422
     */
    default <T> ResponseEntity<ApiResponse<T>> retornarErroUnprocessableEntity(String mensagemErro) {
        return retornarErroPadrao(HttpStatus.UNPROCESSABLE_ENTITY, mensagemErro);
    }

}
