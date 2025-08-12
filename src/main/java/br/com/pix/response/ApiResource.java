package br.com.pix.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public interface ApiResource {
	
	public static final String MSG_SUCESSO = "Executado com sucesso";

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
        return retornarResponsePadrao(HttpStatus.OK, MSG_SUCESSO, dados);
    }
    
    /*
     * HTTP 200
     */
    default <T> ResponseEntity<ApiResponse<T>> retornarSucessoSemConteudo(String mensagem) {
        return retornarResponsePadrao(HttpStatus.OK, mensagem, null);
    }


    /*
     * HTTP 204
     */
    default <T> ResponseEntity<ApiResponse<T>> retornarSemConteudoPadrao(String mensagem) {
        return retornarResponsePadrao(HttpStatus.NO_CONTENT, mensagem, null);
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
