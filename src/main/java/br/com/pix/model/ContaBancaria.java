package br.com.pix.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "conta_bancaria",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_nr_conta_bancaria",
            columnNames = {"nr_conta_bancaria"}
        )
    }
)
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class ContaBancaria {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

    @Column(name = "nr_conta_bancaria", unique = true, length = 8, nullable = false)
    private Integer nrContaBancaria;
    
    @Column(name = "nr_agencia_bancaria", length = 4, nullable = false)
    private Integer nrAgenciaBancaria;
    
    @ManyToOne
    @JoinColumn(
        name = "cpf_cnpj_cliente",
        referencedColumnName = "cpf_cnpj",
        foreignKey = @ForeignKey(name = "fk_contabancaria_cliente_cpfcnpj")
    )
    private Cliente cliente;
    
    @ManyToOne
    @JoinColumn(
        name = "id_tipo_conta",
        referencedColumnName = "id",
        foreignKey = @ForeignKey(name = "fk_contabancaria_tipoconta")
    )
    @JsonManagedReference
    private TipoConta tipoConta;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getNrContaBancaria() {
		return nrContaBancaria;
	}

	public void setNrContaBancaria(Integer nrContaBancaria) {
		this.nrContaBancaria = nrContaBancaria;
	}

	public Integer getNrAgenciaBancaria() {
		return nrAgenciaBancaria;
	}

	public void setNrAgenciaBancaria(Integer nrAgenciaBancaria) {
		this.nrAgenciaBancaria = nrAgenciaBancaria;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public TipoConta getTipoConta() {
		return tipoConta;
	}

	public void setTipoConta(TipoConta tipoConta) {
		this.tipoConta = tipoConta;
	}
}
