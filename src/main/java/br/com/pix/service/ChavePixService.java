package br.com.pix.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import br.com.pix.dto.ChavePixDto;
import br.com.pix.exception.ValidacaoException;
import br.com.pix.model.ChavePix;
import br.com.pix.model.ContaBancaria;
import br.com.pix.model.TipoChavePix;
import br.com.pix.repository.ChavePixRepository;
import br.com.pix.validator.ChavePixValidator;
import jakarta.persistence.EntityNotFoundException;

@Service
public class ChavePixService {
	
	private static final String CHAVE_PIX_NAO_ENCONTRADA = "Chave Pix não encontrada";

	private final ChavePixRepository chavePixRepository;
	
    private final ChavePixValidator chavePixValidator;

	public ChavePixService(ChavePixRepository chavePixRepository, ChavePixValidator chavePixValidator) {
		this.chavePixRepository = chavePixRepository;
		this.chavePixValidator = chavePixValidator;
	}
	
	public ChavePix inserir(ChavePixDto chavePixDto) throws ValidacaoException {
        try {
            // Validações
        	chavePixValidator.validarFormatoChave(chavePixDto);
        	chavePixValidator.validarDuplicidadeChave(chavePixDto);

            // Busca entidades
            TipoChavePix tipoChavePix = chavePixValidator.buscarTipoChavePix(chavePixDto);
            ContaBancaria contaBancaria = chavePixValidator.buscarContaBancaria(chavePixDto);

            // Valida limite de chaves
            chavePixValidator.validarLimiteChaves(contaBancaria);

            // Monta e salva
            ChavePix chavePix = criarChavePix(chavePixDto, tipoChavePix, contaBancaria);
            return chavePixRepository.save(chavePix);

        } catch (DataIntegrityViolationException e) {
            throw new ValidacaoException("Erro de integridade no banco de dados", e);
        }
    }
	
	public ChavePix alterar(UUID id, ChavePixDto dto) throws ValidacaoException {
	    ChavePix chaveExistente = chavePixRepository.findById(id)
	            .orElseThrow(() -> new EntityNotFoundException(CHAVE_PIX_NAO_ENCONTRADA));

	    if (Boolean.FALSE.equals(chaveExistente.isAtiva())) {
	        throw new ValidacaoException("Chave Pix está inativa e não pode ser alterada");
	    }

	    TipoChavePix tipoChavePix = chavePixValidator.buscarTipoChavePix(dto);
	    chaveExistente.setTipoChavePix(tipoChavePix);

	    if (!chaveExistente.getValorChave().equals(dto.getValorChave())) {
	    	chavePixValidator.validarFormatoChave(dto);
	    	chavePixValidator.validarDuplicidadeChave(dto);
	    	chaveExistente.setValorChave(dto.getValorChave());
	    }
	    
	    ContaBancaria contaBancaria = chavePixValidator.buscarContaBancaria(dto);

	    if(!dto.getContaBancaria().getNrAgenciaBancaria().equals(chaveExistente.getContaBancaria().getNrAgenciaBancaria()) ||
	    		!dto.getContaBancaria().getNrContaBancaria().equals(chaveExistente.getContaBancaria().getNrContaBancaria()) ||
	    		!dto.getContaBancaria().getTipoConta().getId().equals(chaveExistente.getContaBancaria().getTipoConta().getId())) {
	    	
		    chaveExistente.setContaBancaria(contaBancaria);
	    }
	    
	    if(!dto.getCliente().getNome().equals(contaBancaria.getCliente().getNome())
	    		|| !dto.getCliente().getSobrenome().equals(contaBancaria.getCliente().getSobrenome())) {
	    	chaveExistente.getContaBancaria().getCliente().setNome(dto.getCliente().getNome());
	    	chaveExistente.getContaBancaria().getCliente().setSobrenome(dto.getCliente().getSobrenome());
	    }

	    chaveExistente.setDataRegistro(LocalDateTime.now());

	    return chavePixRepository.save(chaveExistente);
	}
	
	public ChavePix inativar(UUID id) throws ValidacaoException {
	    ChavePix chave = chavePixRepository.findById(id)
	            .orElseThrow(() -> new EntityNotFoundException(CHAVE_PIX_NAO_ENCONTRADA));

	    if (Boolean.FALSE.equals(chave.isAtiva())) {
	        throw new ValidacaoException("Chave Pix já está inativa");
	    }

	    chave.setAtiva(false);
	    chave.setDataInativacao(LocalDateTime.now());
	    return chavePixRepository.save(chave);
	}

	private ChavePix criarChavePix(ChavePixDto dto, TipoChavePix tipoChavePix, ContaBancaria contaBancaria) {
        ChavePix chavePix = new ChavePix();
        chavePix.setValorChave(dto.getValorChave());
        chavePix.setTipoChavePix(tipoChavePix);
        chavePix.setContaBancaria(contaBancaria);
        chavePix.setDataRegistro(LocalDateTime.now());
        chavePix.setAtiva(Boolean.TRUE);
        chavePix.setNrAgenciaBancaria(contaBancaria.getNrAgenciaBancaria());
        return chavePix;
    }
	
	public ChavePix buscarPorId(UUID id) {
	    return chavePixRepository.findById(id)
	            .orElseThrow(() -> new EntityNotFoundException(CHAVE_PIX_NAO_ENCONTRADA));
	}

	public List<ChavePix> buscarComFiltros(UUID id, Integer tipoChave, String valorChave, String nrAgenciaBancaria, String nrContaBancaria,
            String nomeCliente, LocalDateTime dataInclusao, LocalDateTime dataInativacao) {
		
		Specification<ChavePix> spec = (root, query, cb) -> cb.conjunction();
		
		if(id != null) {
			spec = spec.and((root, query, cb) -> cb.equal(root.get("id"), id));
			return chavePixRepository.findAll(spec);
		}

		if (tipoChave != null) {
			spec = spec.and((root, query, cb) -> cb.equal(root.get("tipoChavePix").get("cdChavePix"), tipoChave));
		}
		if (valorChave != null) {
			spec = spec.and((root, query, cb) -> cb.equal(root.get("valorChave"), valorChave));
		}
		if (nrAgenciaBancaria != null && !nrAgenciaBancaria.isBlank()) {
			spec = spec.and((root, query, cb) -> cb.equal(root.get("nrAgenciaBancaria"), nrAgenciaBancaria));
		}
		if (nrContaBancaria != null && !nrContaBancaria.isBlank()) {
			spec = spec.and((root, query, cb) -> cb.equal(root.get("contaBancaria").get("nrContaBancaria"), nrContaBancaria));
		}
		if (nomeCliente != null && !nomeCliente.isBlank()) {
			spec = spec.and((root, query, cb) ->
				cb.like(cb.lower(root.get("contaBancaria").get("cliente").get("nome")), "%" + nomeCliente.toLowerCase() + "%"));
		}
		if (dataInclusao != null) {
		    spec = spec.and((root, query, cb) -> cb.greaterThanOrEqualTo(root.get("dataRegistro"), dataInclusao));
		}
		if (dataInativacao != null) {
		    spec = spec.and((root, query, cb) -> cb.lessThanOrEqualTo(root.get("dataInativacao"), dataInativacao));
		}
		
		return chavePixRepository.findAll(spec);
	}
}
