package br.com.pix.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.pix.dto.ChavePixDto;
import br.com.pix.exception.ValidacaoException;
import br.com.pix.model.ChavePix;
import br.com.pix.response.ApiResource;
import br.com.pix.response.ApiResponse;
import br.com.pix.service.ChavePixService;
import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/case/chave-pix") 
public class ChavePixController implements ApiResource {
	
	private static final Logger logger = LoggerFactory.getLogger(ChavePixController.class);
	
	private final ChavePixService chavePixService;

    public ChavePixController(ChavePixService chavePixService) {
        this.chavePixService = chavePixService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ChavePix>> criarChavePix(@RequestBody ChavePixDto chavePixDto) {
    	logger.info("Cadastrando chave PIX {} do tipo: {}", chavePixDto.getValorChave(), chavePixDto.getTipoChavePix().getNmChavePix());
    	try {
            ChavePix novaChave = chavePixService.inserir(chavePixDto);
            return retornarSucessoPadrao(novaChave);
    	} catch (ValidacaoException e) {
            return retornarErroUnprocessableEntity(e.getMessage());
        } catch (Exception e) {
            return retornarErroInterno("Ocorreu um erro inesperado ao criar a chave Pix.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ChavePix>> alterarChavePix(
            @PathVariable UUID id,
            @RequestBody ChavePixDto chavePixDto) {
    	logger.info("Alterando chave PIX: {}", chavePixDto.getValorChave());
        try {
            ChavePix chaveAtualizada = chavePixService.alterar(id, chavePixDto);
            return retornarSucessoPadrao(chaveAtualizada);
        } catch (ValidacaoException e) {
            return retornarErroUnprocessableEntity(e.getMessage());
        } catch (Exception e) {
            return retornarErroInterno("Erro inesperado ao alterar a chave Pix.");
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<ChavePix>> deletarChavePix(@PathVariable UUID id) {
    	logger.info("Inativando chave PIX id: {}", id);
        try {
        	ChavePix chaveAtualizada = chavePixService.inativar(id);
        	 return retornarSucessoPadrao(chaveAtualizada);
        } catch (ValidacaoException e) {
            return retornarErroUnprocessableEntity(e.getMessage());
        } catch (Exception e) {
            return retornarErroInterno("Erro inesperado ao inativar a chave Pix.");
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ChavePix>> buscarPorId(@PathVariable UUID id) {
    	logger.info("Consultando chave PIX por id: {}", id);
        try {
            ChavePix chave = chavePixService.buscarPorId(id);
            return retornarSucessoPadrao(chave);
        } catch (EntityNotFoundException e) {
        	return retornarSucessoSemConteudo("A busca não retornou conteúdo");
        } catch (Exception e) {
            return retornarErroInterno("Erro inesperado ao buscar a chave Pix.");
        }
    }
    
    @GetMapping("/buscar")
    public ResponseEntity<ApiResponse<List<ChavePix>>> buscarComFiltros(
    	@RequestParam(required = false) UUID id,
        @RequestParam(required = false) Integer tipoChave,
        @RequestParam(required = false) String valorChave,
        @RequestParam(required = false) String nrAgenciaBancaria,
        @RequestParam(required = false) String nrContaBancaria,
        @RequestParam(required = false) String nomeCliente,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalDateTime  dataInclusao,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalDateTime  dataInativacao
    ) {
    	logger.info("Consultando chave PIX por filtros");
        try {
            List<ChavePix> resultado = chavePixService.buscarComFiltros(
                id, tipoChave, valorChave, nrAgenciaBancaria, nrContaBancaria, nomeCliente, dataInclusao, dataInativacao);
            return retornarSucessoPadrao(resultado);
        } catch (Exception e) {
            return retornarErroInterno("Erro ao buscar chaves Pix com filtros.");
        }
    }
}
