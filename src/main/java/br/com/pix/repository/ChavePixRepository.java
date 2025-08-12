package br.com.pix.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import br.com.pix.model.ChavePix;
import br.com.pix.model.ContaBancaria;

public interface ChavePixRepository extends JpaRepository<ChavePix, UUID>, JpaSpecificationExecutor<ChavePix> {
	
	Long countByContaBancaria(ContaBancaria contaBancaria);
	
	boolean existsByValorChave(String valorChave);
	
}
