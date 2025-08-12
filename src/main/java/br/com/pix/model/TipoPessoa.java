package br.com.pix.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class TipoPessoa {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
    
    private String nmTipoPessoa;
    
    @OneToMany(mappedBy = "tipoPessoa")
    @JsonIgnore
    private List<Cliente> clientes;
    
    private Integer qtMaxChavePixPorConta;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNmTipoPessoa() {
		return nmTipoPessoa;
	}

	public void setNmTipoPessoa(String nmTipoPessoa) {
		this.nmTipoPessoa = nmTipoPessoa;
	}

	public List<Cliente> getClientes() {
		return clientes;
	}

	public void setClientes(List<Cliente> clientes) {
		this.clientes = clientes;
	}

	public Integer getQtMaxChavePixPorConta() {
		return qtMaxChavePixPorConta;
	}

	public void setQtMaxChavePixPorConta(Integer qtMaxChavePixPorConta) {
		this.qtMaxChavePixPorConta = qtMaxChavePixPorConta;
	}
}
