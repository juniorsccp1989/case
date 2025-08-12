package br.com.pix.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.pix.model.TipoChavePix;

public interface TipoChavePixRepository extends JpaRepository<TipoChavePix, Long> {

	Optional<TipoChavePix> findByCdChavePix(Integer cdChavePix);
}
