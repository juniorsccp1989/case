package br.com.pix.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.jpa.domain.Specification;

import br.com.pix.dto.ChavePixDto;
import br.com.pix.dto.ClienteDto;
import br.com.pix.dto.ContaBancariaDto;
import br.com.pix.dto.TipoChavePixDto;
import br.com.pix.dto.TipoContaDto;
import br.com.pix.exception.ValidacaoException;
import br.com.pix.model.ChavePix;
import br.com.pix.model.Cliente;
import br.com.pix.model.ContaBancaria;
import br.com.pix.model.TipoChavePix;
import br.com.pix.model.TipoConta;
import br.com.pix.repository.ChavePixRepository;
import br.com.pix.validator.ChavePixValidator;
import jakarta.persistence.EntityNotFoundException;

@ExtendWith(MockitoExtension.class)
class ChavePixServiceTest {

    @Mock
    private ChavePixRepository repository;

    @Mock
    private ChavePixValidator validator;

    @InjectMocks
    private ChavePixService service;

    private UUID id;
    private ChavePix chavePix;
    private ContaBancaria contaBancaria;
    private ChavePixDto dto;
    private ContaBancariaDto contaBancariaDto;
    private TipoContaDto tipoContaDto;
    private TipoConta tipoConta;
    private TipoChavePix tipoChavePix;
    private Cliente cliente;
    private ClienteDto clienteDto;
    
    @BeforeEach
    void setUp() {
        id = UUID.randomUUID();
        
        tipoConta = new TipoConta();
        tipoConta.setId(1L);
        
        tipoChavePix = new TipoChavePix();
        tipoChavePix.setCdChavePix(1);
        
        cliente = new Cliente();
        cliente.setNome("João");
        cliente.setSobrenome("Santos");
      
        contaBancaria = new ContaBancaria();
        contaBancaria.setNrAgenciaBancaria(1234);
        contaBancaria.setNrContaBancaria(12345678);
        contaBancaria.setTipoConta(tipoConta);
        contaBancaria.setCliente(cliente);

        chavePix = new ChavePix();
        chavePix.setId(id);
        chavePix.setValorChave("12345678900");
        chavePix.setAtiva(true);
        chavePix.setDataRegistro(LocalDateTime.now());
        chavePix.setContaBancaria(contaBancaria);
        chavePix.setTipoChavePix(tipoChavePix);
        
        tipoContaDto = new TipoContaDto();
        tipoContaDto.setId(2L);
        
        clienteDto = new ClienteDto();
        clienteDto.setNome("João");
        clienteDto.setSobrenome("Silva");

        contaBancariaDto = new ContaBancariaDto();
        contaBancariaDto.setNrAgenciaBancaria(1234);
        contaBancariaDto.setNrContaBancaria(12345678);
        contaBancariaDto.setTipoConta(tipoContaDto);

        dto = new ChavePixDto();
        dto.setValorChave("12345678900");
        dto.setContaBancaria(contaBancariaDto);
        dto.setCliente(clienteDto);
        dto.setTipoChavePix(new TipoChavePixDto());
    }

    @Test
    void inserir_sucesso() throws Exception {
        doNothing().when(validator).validarFormatoChave(dto);
        when(repository.save(any())).thenReturn(chavePix);
        
        when(validator.buscarTipoChavePix(dto)).thenReturn(new TipoChavePix());
        when(validator.buscarContaBancaria(dto)).thenReturn(new ContaBancaria());

        ChavePix result = service.inserir(dto);

        assertEquals(chavePix, result);
        verify(validator).validarFormatoChave(dto);
        verify(repository).save(any(ChavePix.class));
    }

    @Test
    void inserir_erroValidacao() throws Exception {
        doThrow(new ValidacaoException("Chave inválida")).when(validator).validarFormatoChave(dto);

        ValidacaoException ex = assertThrows(ValidacaoException.class, () -> service.inserir(dto));
        assertEquals("Chave inválida", ex.getMessage());
        verify(repository, never()).save(any());
    }
    
    @Test
    void inserir_erroDataIntegrity() throws ValidacaoException {
        doThrow(new DataIntegrityViolationException("Erro de integridade no banco de dados")).when(repository).save(any(ChavePix.class));
        
        when(validator.buscarTipoChavePix(dto)).thenReturn(new TipoChavePix());
        when(validator.buscarContaBancaria(dto)).thenReturn(new ContaBancaria());

        ValidacaoException ex = assertThrows(ValidacaoException.class, () -> service.inserir(dto));
        assertEquals("Erro de integridade no banco de dados", ex.getMessage());
        verify(repository).save(any(ChavePix.class));
    }

    @Test
    void alterar_sucesso() throws Exception {
        when(repository.findById(id)).thenReturn(Optional.of(chavePix));
        when(repository.save(any())).thenReturn(chavePix);
        
        when(validator.buscarContaBancaria(dto)).thenReturn(contaBancaria);

        dto.setValorChave("0987654321");
        
        ChavePix result = service.alterar(id, dto);

        assertEquals(chavePix, result);
        verify(repository).save(chavePix);
    }

    @Test
    void alterar_naoEncontrado() {
        when(repository.findById(id)).thenReturn(Optional.empty());

        EntityNotFoundException ex = assertThrows(EntityNotFoundException.class, () -> service.alterar(id, dto));
        assertEquals("Chave Pix não encontrada", ex.getMessage());
    }
    
    @Test
    void alterar_chaveInativa() {
    	when(repository.findById(id)).thenReturn(Optional.of(chavePix));
    	chavePix.setAtiva(Boolean.FALSE);

    	ValidacaoException ex = assertThrows(ValidacaoException.class, () -> service.alterar(id, dto));
        assertEquals("Chave Pix está inativa e não pode ser alterada", ex.getMessage());
    }

    @Test
    void inativar_sucesso() throws Exception {
        when(repository.findById(id)).thenReturn(Optional.of(chavePix));
        when(repository.save(any())).thenReturn(chavePix);

        ChavePix result = service.inativar(id);

        assertFalse(result.isAtiva());
        verify(repository).save(chavePix);
    }
    
    @Test
    void inativar_chaveInativa() {
        when(repository.findById(id)).thenReturn(Optional.of(chavePix));
        chavePix.setAtiva(Boolean.FALSE);

    	ValidacaoException ex = assertThrows(ValidacaoException.class, () -> service.inativar(id));
        assertEquals("Chave Pix já está inativa", ex.getMessage());
    }

    @Test
    void inativar_naoEncontrado() {
        when(repository.findById(id)).thenReturn(Optional.empty());

        EntityNotFoundException ex = assertThrows(EntityNotFoundException.class, () -> service.inativar(id));
        assertEquals("Chave Pix não encontrada", ex.getMessage());
    }

    @Test
    void buscarPorId_sucesso() {
        when(repository.findById(id)).thenReturn(Optional.of(chavePix));

        ChavePix result = service.buscarPorId(id);

        assertEquals(chavePix, result);
    }

    @Test
    void buscarPorId_naoEncontrado() {
        when(repository.findById(id)).thenReturn(Optional.empty());

        EntityNotFoundException ex = assertThrows(EntityNotFoundException.class, () -> service.buscarPorId(id));
        assertEquals("Chave Pix não encontrada", ex.getMessage());
    }

    @Test
    void buscarComFiltros_sucesso() {
        when(repository.findAll(ArgumentMatchers.<Specification<ChavePix>>any()))
                .thenReturn(List.of(chavePix));

        LocalDateTime now = LocalDateTime.now();
        List<ChavePix> result = service.buscarComFiltros(null, 1, "12345678900", "123", "456", "João", now, now);

        assertEquals(1, result.size());
        assertEquals(chavePix, result.get(0));
        verify(repository).findAll(ArgumentMatchers.<Specification<ChavePix>>any());
    }
    
    @Test
    void buscarComFiltros_parametrosNull() {
        when(repository.findAll(ArgumentMatchers.<Specification<ChavePix>>any()))
                .thenReturn(new ArrayList<>());
        
        List<ChavePix> result = service.buscarComFiltros(null, null, null, null, null, null, null, null);

        assertEquals(0, result.size());
        verify(repository).findAll(ArgumentMatchers.<Specification<ChavePix>>any());
    }
    
    @Test
    void buscarComFiltros_idNonNull() {
        when(repository.findAll(ArgumentMatchers.<Specification<ChavePix>>any()))
                .thenReturn(List.of(chavePix));
        
        UUID idChavePix = UUID.randomUUID();
        
        List<ChavePix> result = service.buscarComFiltros(idChavePix, null, null, null, null, null, null, null);

        assertEquals(1, result.size());
        assertEquals(chavePix, result.get(0));
        verify(repository).findAll(ArgumentMatchers.<Specification<ChavePix>>any());
    }

}
