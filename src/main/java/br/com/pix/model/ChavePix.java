package br.com.pix.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ChavePix {
	
    @Id
    @GeneratedValue
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

	@Column(name = "valor_chave", unique = true, length = 77, nullable = false)
    private String valorChave;

    @ManyToOne
    @JoinColumn(name = "cd_chave_pix", 
                referencedColumnName = "cd_chave_pix",
                foreignKey = @ForeignKey(name = "fk_chavepix_tipochavepix"))
    private TipoChavePix tipoChavePix;
    
    @ManyToOne
    @JoinColumn(name = "nr_conta_bancaria",
        		referencedColumnName = "nr_conta_bancaria",
        		foreignKey = @ForeignKey(name = "fk_chavepix_contabancaria")
    )
	private ContaBancaria contaBancaria;
    
    private Integer nrAgenciaBancaria;
    
    private Boolean ativa;
    
    private LocalDateTime dataRegistro;
    
    private LocalDateTime dataInativacao;


	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getValorChave() {
		return valorChave;
	}

	public void setValorChave(String valorChave) {
		this.valorChave = valorChave;
	}

	public TipoChavePix getTipoChavePix() {
		return tipoChavePix;
	}

	public void setTipoChavePix(TipoChavePix tipoChavePix) {
		this.tipoChavePix = tipoChavePix;
	}

	public ContaBancaria getContaBancaria() {
		return contaBancaria;
	}

	public void setContaBancaria(ContaBancaria contaBancaria) {
		this.contaBancaria = contaBancaria;
	}

	public LocalDateTime getDataRegistro() {
		return dataRegistro;
	}

	public void setDataRegistro(LocalDateTime dataRegistro) {
		this.dataRegistro = dataRegistro;
	}

	public Integer getNrAgenciaBancaria() {
		return nrAgenciaBancaria;
	}

	public void setNrAgenciaBancaria(Integer nrAgenciaBancaria) {
		this.nrAgenciaBancaria = nrAgenciaBancaria;
	}

	public Boolean isAtiva() {
		return ativa;
	}

	public void setAtiva(Boolean ativa) {
		this.ativa = ativa;
	}

	public LocalDateTime getDataInativacao() {
		return dataInativacao;
	}

	public void setDataInativacao(LocalDateTime dataInativacao) {
		this.dataInativacao = dataInativacao;
	}
}
