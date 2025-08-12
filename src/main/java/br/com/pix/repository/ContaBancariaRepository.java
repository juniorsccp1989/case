package br.com.pix.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.pix.model.ContaBancaria;

public interface ContaBancariaRepository extends JpaRepository<ContaBancaria, Long> {

	Optional<ContaBancaria> findByNrContaBancaria(Integer nrContaBancaria);
}
