package br.com.pix.dto;

public class ContaBancariaDto {
	
	private TipoContaDto tipoConta;
	private Integer nrAgenciaBancaria;
	private Integer nrContaBancaria;
	
	public TipoContaDto getTipoConta() {
		return tipoConta;
	}
	public void setTipoConta(TipoContaDto tipoConta) {
		this.tipoConta = tipoConta;
	}
	public Integer getNrAgenciaBancaria() {
		return nrAgenciaBancaria;
	}
	public void setNrAgenciaBancaria(Integer nrAgenciaBancaria) {
		this.nrAgenciaBancaria = nrAgenciaBancaria;
	}
	public Integer getNrContaBancaria() {
		return nrContaBancaria;
	}
	public void setNrContaBancaria(Integer nrContaBancaria) {
		this.nrContaBancaria = nrContaBancaria;
	}
}
