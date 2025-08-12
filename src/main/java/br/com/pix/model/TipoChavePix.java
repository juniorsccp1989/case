package br.com.pix.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TipoChavePix {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
    
    @Column(name = "cd_chave_pix", unique = true)
    private Integer cdChavePix;
    
    @Column(name = "nm_chave_pix", length = 9)
    private String nmChavePix;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getCdChavePix() {
		return cdChavePix;
	}

	public void setCdChavePix(Integer cdChavePix) {
		this.cdChavePix = cdChavePix;
	}

	public String getNmChavePix() {
		return nmChavePix;
	}

	public void setNmChavePix(String nmChavePix) {
		this.nmChavePix = nmChavePix;
	}
}
