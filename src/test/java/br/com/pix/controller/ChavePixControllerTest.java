package br.com.pix.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import br.com.pix.dto.ChavePixDto;
import br.com.pix.dto.TipoChavePixDto;
import br.com.pix.exception.ValidacaoException;
import br.com.pix.model.ChavePix;
import br.com.pix.response.ApiResponse;
import br.com.pix.service.ChavePixService;
import jakarta.persistence.EntityNotFoundException;

class ChavePixControllerTest {

    @Mock
    private ChavePixService chavePixService;

    @InjectMocks
    private ChavePixController controller;

    private ChavePix chavePix;
    private UUID id;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        id = UUID.randomUUID();        
        chavePix = new ChavePix();
        chavePix.setId(id);
        chavePix.setValorChave("12345678900");
        chavePix.setAtiva(true);
        chavePix.setDataRegistro(LocalDateTime.now());
    }

    @Test
    void criarChavePix_sucesso() throws Exception {
        ChavePixDto dto = new ChavePixDto();
        TipoChavePixDto tipoChavePixDto = new TipoChavePixDto();
        tipoChavePixDto.setNmChavePix("CPF");
        dto.setTipoChavePix(tipoChavePixDto);
        when(chavePixService.inserir(any())).thenReturn(chavePix);

        ResponseEntity<ApiResponse<ChavePix>> response = controller.criarChavePix(dto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(chavePix, response.getBody().getDados());
        verify(chavePixService, times(1)).inserir(dto);
    }

    @Test
    void criarChavePix_erroValidacao() throws Exception {
        ChavePixDto dto = new ChavePixDto();
        TipoChavePixDto tipoChavePixDto = new TipoChavePixDto();
        tipoChavePixDto.setNmChavePix("CPF");
        dto.setTipoChavePix(tipoChavePixDto);
        when(chavePixService.inserir(any())).thenThrow(new ValidacaoException("Erro de validação"));

        ResponseEntity<ApiResponse<ChavePix>> response = controller.criarChavePix(dto);

        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        assertEquals("Erro de validação", response.getBody().getMensagem());
    }

    @Test
    void criarChavePix_erroGenerico() throws Exception {
        ChavePixDto dto = new ChavePixDto();
        TipoChavePixDto tipoChavePixDto = new TipoChavePixDto();
        tipoChavePixDto.setNmChavePix("CPF");
        dto.setTipoChavePix(tipoChavePixDto);
        when(chavePixService.inserir(any())).thenThrow(new RuntimeException());

        ResponseEntity<ApiResponse<ChavePix>> response = controller.criarChavePix(dto);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertTrue(response.getBody().getMensagem().contains("Ocorreu um erro inesperado"));
    }

    @Test
    void alterarChavePix_sucesso() throws Exception {
        ChavePixDto dto = new ChavePixDto();
        when(chavePixService.alterar(eq(id), any())).thenReturn(chavePix);

        ResponseEntity<ApiResponse<ChavePix>> response = controller.alterarChavePix(id, dto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(chavePix, response.getBody().getDados());
    }

    @Test
    void alterarChavePix_erroValidacao() throws Exception {
        ChavePixDto dto = new ChavePixDto();
        when(chavePixService.alterar(eq(id), any())).thenThrow(new ValidacaoException("Erro ao alterar"));

        ResponseEntity<ApiResponse<ChavePix>> response = controller.alterarChavePix(id, dto);

        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        assertEquals("Erro ao alterar", response.getBody().getMensagem());
    }
    
    @Test
    void alterarChavePix_erroGenerico() throws Exception {
        ChavePixDto dto = new ChavePixDto();
        when(chavePixService.alterar(eq(id), any())).thenThrow(new RuntimeException());

        ResponseEntity<ApiResponse<ChavePix>> response = controller.alterarChavePix(id, dto);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertTrue(response.getBody().getMensagem().contains("Erro inesperado ao alterar a chave Pix."));
    }

    @Test
    void deletarChavePix_sucesso() throws Exception {
        when(chavePixService.inativar(id)).thenReturn(chavePix);

        ResponseEntity<ApiResponse<ChavePix>> response = controller.deletarChavePix(id);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(chavePix, response.getBody().getDados());
    }
    
    @Test
    void deletarChavePix_erroValidacao() throws Exception {
        when(chavePixService.inativar(id)).thenThrow(new ValidacaoException("Erro ao inativar"));

        ResponseEntity<ApiResponse<ChavePix>> response = controller.deletarChavePix(id);

        assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());
        assertEquals("Erro ao inativar", response.getBody().getMensagem());
    }
    
    @Test
    void deletarChavePix_erroGenerico() throws Exception {
        when(chavePixService.inativar(id)).thenThrow(new RuntimeException());

        ResponseEntity<ApiResponse<ChavePix>> response = controller.deletarChavePix(id);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertTrue(response.getBody().getMensagem().contains("Erro inesperado ao inativar a chave Pix."));
    }

    @Test
    void buscarPorId_sucesso() {
        when(chavePixService.buscarPorId(id)).thenReturn(chavePix);

        ResponseEntity<ApiResponse<ChavePix>> response = controller.buscarPorId(id);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(chavePix, response.getBody().getDados());
    }
    
    @Test
    void buscarPorId_erro() {
        when(chavePixService.buscarPorId(id)).thenThrow(new RuntimeException());

        ResponseEntity<ApiResponse<ChavePix>> response = controller.buscarPorId(id);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertTrue(response.getBody().getMensagem().contains("Erro inesperado ao buscar a chave Pix."));
    }
    
    @Test
    void buscarPorId_semConteudo() {
        when(chavePixService.buscarPorId(id)).thenThrow(new EntityNotFoundException());

        ResponseEntity<ApiResponse<ChavePix>> response = controller.buscarPorId(id);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().getMensagem().contains("A busca não retornou conteúdo"));
    }

    @Test
    void buscarComFiltros_sucesso() {
        when(chavePixService.buscarComFiltros(any(), any(), any(), any(), any(), any(), any(), any()))
                .thenReturn(List.of(chavePix));

        ResponseEntity<ApiResponse<List<ChavePix>>> response = controller.buscarComFiltros(null,
                1, "12345678900", "1234", "56789", "João", LocalDateTime.now(), LocalDateTime.now()
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().getDados().size());
        assertEquals(chavePix, response.getBody().getDados().get(0));
    }
    
    @Test
    void buscarComFiltros_erro() {
        when(chavePixService.buscarComFiltros(any(), any(), any(), any(), any(), any(), any(), any()))
                .thenThrow(new RuntimeException());

        ResponseEntity<ApiResponse<List<ChavePix>>> response = controller.buscarComFiltros(null,
                1, "12345678900", "1234", "56789", "João", LocalDateTime.now(), LocalDateTime.now()
        );
        
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertTrue(response.getBody().getMensagem().contains("Erro ao buscar chaves Pix com filtros."));
    }
}

