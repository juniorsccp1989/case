package br.com.pix.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class TipoConta {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
    
    @Column(name = "nm_tipo_conta", length = 10, nullable = false)
    private String nmTipoConta;
    
    @OneToMany(mappedBy = "tipoConta")
    @JsonBackReference
    private List<ContaBancaria> contaBancaria;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNmTipoConta() {
		return nmTipoConta;
	}

	public void setNmTipoConta(String nmTipoConta) {
		this.nmTipoConta = nmTipoConta;
	}

	public List<ContaBancaria> getContaBancaria() {
		return contaBancaria;
	}

	public void setContaBancaria(List<ContaBancaria> contaBancaria) {
		this.contaBancaria = contaBancaria;
	}
}
