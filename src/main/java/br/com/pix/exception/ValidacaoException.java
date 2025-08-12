package br.com.pix.exception;

public class ValidacaoException extends Exception {

	private static final long serialVersionUID = 1L;

	public ValidacaoException(String mensagem) {
		super(mensagem);
	}
	
	public ValidacaoException(String mensagem, Exception e) {
		super(mensagem, e);
	}
}
