package br.com.pix.validator;

import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.stereotype.Component;

import br.com.pix.dto.ChavePixDto;
import br.com.pix.dto.TipoChavePixDto;
import br.com.pix.exception.ValidacaoException;
import br.com.pix.model.ContaBancaria;
import br.com.pix.model.TipoChavePix;
import br.com.pix.repository.ChavePixRepository;
import br.com.pix.repository.ContaBancariaRepository;
import br.com.pix.repository.TipoChavePixRepository;

@Component
public class ChavePixValidator {

    private final ChavePixRepository chavePixRepository;

    private final TipoChavePixRepository tipoChavePixRepository;

    private final ContaBancariaRepository contaBancariaRepository;
    

    public ChavePixValidator(ChavePixRepository chavePixRepository, TipoChavePixRepository tipoChavePixRepository, ContaBancariaRepository contaBancariaRepository) {
        this.chavePixRepository = chavePixRepository;
        this.tipoChavePixRepository = tipoChavePixRepository;
        this.contaBancariaRepository = contaBancariaRepository;
    }

    public void validarFormatoChave(ChavePixDto dto) throws ValidacaoException {
        if (!isTipoChavePixValida(dto.getTipoChavePix(), dto.getValorChave())) {
            throw new ValidacaoException("Valor da chave não atende ao formato!");
        }
    }

    public void validarDuplicidadeChave(ChavePixDto dto) throws ValidacaoException {
        if (chavePixRepository.existsByValorChave(dto.getValorChave())) {
            throw new ValidacaoException("Valor da chave já cadastrado");
        }
    }

    public TipoChavePix buscarTipoChavePix(ChavePixDto dto) throws ValidacaoException {
        return tipoChavePixRepository.findByCdChavePix(dto.getTipoChavePix().getCdChavePix())
                .orElseThrow(() -> new ValidacaoException("TipoChavePix não encontrado"));
    }

    public ContaBancaria buscarContaBancaria(ChavePixDto dto) throws ValidacaoException {
        return contaBancariaRepository.findByNrContaBancaria(dto.getContaBancaria().getNrContaBancaria())
                .orElseThrow(() -> new ValidacaoException("Conta bancária não encontrada"));
    }

    public void validarLimiteChaves(ContaBancaria contaBancaria) throws ValidacaoException {
        Long quantidadeChavePix = chavePixRepository.countByContaBancaria(contaBancaria);
        if (quantidadeChavePix >= contaBancaria.getCliente().getTipoPessoa().getQtMaxChavePixPorConta()) {
            throw new ValidacaoException("Limite de quantidade de chaves pix por conta atingido");
        }
    }

    public boolean isTipoChavePixValida(TipoChavePixDto tipoChavePixDto, String valorChavePix) {
		
	    if (tipoChavePixDto == null || valorChavePix == null || valorChavePix.isBlank()) {
	        return false;
	    }

	    switch (tipoChavePixDto.getCdChavePix()) {
	        case 1: // CPF
	            return isCpfValido(valorChavePix);

	        case 2: // CNPJ
	            return isCnpjValido(valorChavePix);

	        case 3: // E-mail
	        	return EmailValidator.getInstance().isValid(valorChavePix) && valorChavePix.length() <= 77;

	        case 4: // Celular
	            return valorChavePix.matches("^\\+55\\d{3}\\d{8,9}$");

	        case 5: // Chave Aleatória
	            return valorChavePix.matches("^[a-fA-F0-9\\-]{36}$");

	        default:
	            return false;
	    }
	}

	private boolean isCpfValido(String cpf) {
	    if (cpf == null || cpf.length() != 11 || cpf.matches("(\\d)\\1{10}")) {
	        return false;
	    }

	    try {
	        int soma = 0;
	        for (int i = 0; i < 9; i++) {
	            soma += Character.getNumericValue(cpf.charAt(i)) * (10 - i);
	        }
	        int digito1 = (soma * 10) % 11;
	        if (digito1 == 10) digito1 = 0;
	        if (digito1 != Character.getNumericValue(cpf.charAt(9))) return false;

	        soma = 0;
	        for (int i = 0; i < 10; i++) {
	            soma += Character.getNumericValue(cpf.charAt(i)) * (11 - i);
	        }
	        int digito2 = (soma * 10) % 11;
	        if (digito2 == 10) digito2 = 0;

	        return digito2 == Character.getNumericValue(cpf.charAt(10));
	    } catch (NumberFormatException e) {
	        return false;
	    }
	}

	private boolean isCnpjValido(String cnpj) {
	    if (cnpj == null || cnpj.length() != 14 || cnpj.matches("(\\d)\\1{13}")) {
	        return false;
	    }

	    try {
	        int[] pesos1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
	        int[] pesos2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

	        int soma = 0;
	        for (int i = 0; i < 12; i++) {
	            soma += Character.getNumericValue(cnpj.charAt(i)) * pesos1[i];
	        }
	        int digito1 = soma % 11;
	        digito1 = (digito1 < 2) ? 0 : 11 - digito1;
	        if (digito1 != Character.getNumericValue(cnpj.charAt(12))) return false;

	        soma = 0;
	        for (int i = 0; i < 13; i++) {
	            soma += Character.getNumericValue(cnpj.charAt(i)) * pesos2[i];
	        }
	        int digito2 = soma % 11;
	        digito2 = (digito2 < 2) ? 0 : 11 - digito2;

	        return digito2 == Character.getNumericValue(cnpj.charAt(13));
	    } catch (NumberFormatException e) {
	        return false;
	    }
	}
}
