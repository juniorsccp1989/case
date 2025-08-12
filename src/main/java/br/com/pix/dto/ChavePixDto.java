package br.com.pix.dto;

public class ChavePixDto {
	
	private String valorChave;
	private TipoChavePixDto tipoChavePix;
	private ContaBancariaDto contaBancaria;
	private ClienteDto cliente;
	
	public String getValorChave() {
		return valorChave;
	}
	public void setValorChave(String valorChave) {
		this.valorChave = valorChave;
	}
	public TipoChavePixDto getTipoChavePix() {
		return tipoChavePix;
	}
	public void setTipoChavePix(TipoChavePixDto tipoChavePix) {
		this.tipoChavePix = tipoChavePix;
	}
	public ContaBancariaDto getContaBancaria() {
		return contaBancaria;
	}
	public void setContaBancaria(ContaBancariaDto contaBancaria) {
		this.contaBancaria = contaBancaria;
	}
	public ClienteDto getCliente() {
		return cliente;
	}
	public void setCliente(ClienteDto cliente) {
		this.cliente = cliente;
	}
}
