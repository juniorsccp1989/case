USE bdpix;

INSERT INTO tipo_pessoa (nm_tipo_pessoa, qt_max_chave_pix_por_conta)
SELECT 'Pessoa Física', 5 FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM tipo_pessoa WHERE nm_tipo_pessoa = 'Pessoa Física'
	);

INSERT INTO tipo_pessoa (nm_tipo_pessoa, qt_max_chave_pix_por_conta)
SELECT 'Pessoa Jurídica', 20 FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM tipo_pessoa WHERE nm_tipo_pessoa = 'Pessoa Jurídica'
	);
	
INSERT INTO tipo_chave_pix (cd_chave_pix, nm_chave_pix)
SELECT 1, 'CPF' FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM tipo_chave_pix WHERE cd_chave_pix = 1
	);

INSERT INTO tipo_chave_pix (cd_chave_pix, nm_chave_pix)
SELECT 2, 'CNPJ' FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM tipo_chave_pix WHERE cd_chave_pix = 2
	);
	
INSERT INTO tipo_chave_pix (cd_chave_pix, nm_chave_pix)
SELECT 3, 'E-mail' FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM tipo_chave_pix WHERE cd_chave_pix = 3
	);
	
INSERT INTO tipo_chave_pix (cd_chave_pix, nm_chave_pix)
SELECT 4, 'Celular' FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM tipo_chave_pix WHERE cd_chave_pix = 4
	);
	
INSERT INTO tipo_chave_pix (cd_chave_pix, nm_chave_pix)
SELECT 5, 'Aleatória' FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM tipo_chave_pix WHERE cd_chave_pix = 5
	);
	
INSERT INTO tipo_conta (nm_tipo_conta)
SELECT 'Corrente' FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM tipo_conta WHERE nm_tipo_conta = 'Conta Corrente'
	);
	
INSERT INTO tipo_conta (nm_tipo_conta)
SELECT 'Poupança' FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM tipo_conta WHERE nm_tipo_conta = 'Conta Poupança'
	);
	
INSERT INTO cliente (nome, sobrenome, cpf_cnpj, id_tipo_pessoa)
SELECT 'Carlos', 'Junior', '86895462007', 1  FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM cliente WHERE cpf_cnpj = '86895462007'
	);
	
INSERT INTO cliente (nome, sobrenome, cpf_cnpj, id_tipo_pessoa)
SELECT 'Cliente', 'PJ', '39795014000184', 2  FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM cliente WHERE cpf_cnpj = '39795014000184'
	);
	
INSERT INTO conta_bancaria (nr_conta_bancaria, nr_agencia_bancaria, cpf_cnpj_cliente, id_tipo_conta)
SELECT 624140, '0644', '86895462007', 1 FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM conta_bancaria WHERE nr_conta_bancaria = 624140
	);
	
INSERT INTO conta_bancaria (nr_conta_bancaria, nr_agencia_bancaria, cpf_cnpj_cliente, id_tipo_conta)
SELECT 987654, '1234', '39795014000184', 2 FROM DUAL
	WHERE NOT EXISTS (
	    SELECT 1 FROM conta_bancaria WHERE nr_conta_bancaria = 987654
	);