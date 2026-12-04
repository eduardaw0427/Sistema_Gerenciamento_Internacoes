CREATE DATABASE sistema_internacao;

CREATE TABLE endereco (
	id_endereco INT NOT NULL AUTO_INCREMENT,
    rua VARCHAR(45),
    numero VARCHAR(10),
    complemento VARCHAR(45),
    bairro VARCHAR(45),
    cidade VARCHAR(45),
    uf VARCHAR(2),
    cep VARCHAR(10),
    PRIMARY KEY (id_endereco)
);
    
CREATE TABLE MEDICO (
    id_medico INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(45) NOT NULL,
    especialidade VARCHAR(50) NOT NULL
);

CREATE TABLE SETOR (
    id_setor INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(45) NOT NULL
);

CREATE TABLE TIPO_QUARTO (
    id_tipo_quarto INT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(100) NOT NULL,
    capacidade_maxima INT NOT NULL
);

CREATE TABLE PACIENTE (
    id_paciente INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(45) NOT NULL,
    sobrenome VARCHAR(50) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(20),
    dataNascimento DATE NOT NULL,
    id_endereco INT NOT NULL,
    CONSTRAINT fk_paciente_endereco FOREIGN KEY (id_endereco) REFERENCES ENDERECO(id_endereco)
);

CREATE TABLE QUARTO (
    id_quarto INT AUTO_INCREMENT PRIMARY KEY,
    numeroQuarto VARCHAR(10) NOT NULL,
    id_setor INT NOT NULL,
    id_tipo_quarto INT NOT NULL,
    CONSTRAINT fk_quarto_setor FOREIGN KEY (id_setor) REFERENCES SETOR(id_setor),
    CONSTRAINT fk_quarto_tipo FOREIGN KEY (id_tipo_quarto) REFERENCES TIPO_QUARTO(id_tipo_quarto)
);

CREATE TABLE LEITO (
    id_leito INT AUTO_INCREMENT PRIMARY KEY,
    numeroLeito VARCHAR(10) NOT NULL,
    id_quarto INT NOT NULL,
    CONSTRAINT fk_leito_quarto FOREIGN KEY (id_quarto) REFERENCES QUARTO(id_quarto)
);

CREATE TABLE INTERNACAO (
    id_internacao INT AUTO_INCREMENT PRIMARY KEY,
    motivoInternacao VARCHAR(200) NOT NULL,
    dataEntrada DATETIME NOT NULL,
    dataAlta DATETIME,
    carater_internacao ENUM('Eletiva', 'Urgencia', 'Emergencia') NOT NULL,
    forma_custeio ENUM('SUS', 'Convenio', 'Particular') NOT NULL,
    id_paciente INT NOT NULL,
    id_leito INT NOT NULL,
    id_medico INT NOT NULL,
    CONSTRAINT fk_internacao_paciente FOREIGN KEY (id_paciente) REFERENCES PACIENTE(id_paciente),
    CONSTRAINT fk_internacao_leito FOREIGN KEY (id_leito) REFERENCES LEITO(id_leito),
    CONSTRAINT fk_internacao_medico FOREIGN KEY (id_medico) REFERENCES MEDICO(id_medico)
);

INSERT INTO ENDERECO (rua, numero, complemento, bairro, cidade, uf, cep) VALUES
('Rua XV de Novembro', '120', 'Apto 201', 'Centro', 'Rio do Sul', 'SC', '89160-000'),
('Alameda Aristiliano Ramos', '450', NULL, 'Jardim América', 'Rio do Sul', 'SC', '89160-150'),
('Rua Bulcão Viana', '88', 'Casa', 'Budag', 'Rio do Sul', 'SC', '89165-300'),
('Avenida Oscar Barcelos', '1015', 'Sala 02', 'Centro', 'Rio do Sul', 'SC', '89160-035'),
('Rua Coelho Neto', '310', NULL, 'Canoas', 'Rio do Sul', 'SC', '89163-110'),
('Rua São João', '55', 'Bloco B', 'Santana', 'Rio do Sul', 'SC', '89162-040'),
('Estrada Madeira', '1420', 'Sítio', 'Barra do Trombudo', 'Rio do Sul', 'SC', '89164-500'),
('Rua Wenceslau Borini', '790', NULL, 'Canta Galo', 'Rio do Sul', 'SC', '89163-000'),
('Rua Carlos Gomes', '215', 'Apto 104', 'Eugênio Schneider', 'Rio do Sul', 'SC', '89165-120'),
('Rua Tuiuti', '640', NULL, 'Progresso', 'Rio do Sul', 'SC', '89161-200');

INSERT INTO MEDICO (nome, especialidade) VALUES
('Dr. Carlos Eduardo Silva', 'Cardiologia'),
('Dra. Mariana Costa', 'Ortopedia e Traumatologia'),
('Dr. Roberto Almeida', 'Cirurgia Geral'),
('Dra. Fernanda Oliveira', 'Clínica Médica'),
('Dr. Lucas Mendes', 'Neurologia'),
('Dra. Juliana Santos', 'Pediatria');

INSERT INTO SETOR (nome) VALUES
('UTI Geral'),
('Enfermaria Clínica'),
('Ala Cirúrgica'),
('Pediatria'),
('Cardiologia');

INSERT INTO TIPO_QUARTO (descricao, capacidade_maxima) VALUES
('Apartamento Individual', 1),
('Enfermaria Dupla', 2),
('Enfermaria Coletiva', 4),
('Box de Terapia Intensiva', 1);

INSERT INTO PACIENTE (nome, sobrenome, cpf, telefone, dataNascimento, id_endereco) VALUES
('João', 'Pereira', '111.222.333-44', '(47) 99111-2233', '1980-05-14', 1),
('Maria', 'Fernandes', '222.333.444-55', '(47) 99222-3344', '1965-11-22', 2),
('Pedro', 'Henrique Souza', '333.444.555-66', '(47) 99333-4455', '1992-03-08', 3),
('Ana', 'Clara Rodrigues', '444.555.666-77', '(47) 99444-5566', '2015-08-30', 4),
('José', 'Carlos Martins', '555.666.777-88', '(47) 99555-6677', '1954-01-19', 5),
('Camila', 'Alves', '666.777.888-99', '(47) 99666-7788', '1988-07-12', 6),
('Rafael', 'Gomes', '777.888.999-00', '(47) 99777-8899', '1975-09-25', 7),
('Beatriz', 'Lima', '888.999.000-11', '(47) 99888-9900', '2001-12-03', 8),
('Antônio', 'Ribeiro', '999.000.111-22', '(47) 99999-0011', '1948-04-17', 9),
('Patrícia', 'Nogueira', '000.111.222-33', '(47) 99000-1122', '1995-06-28', 10);

INSERT INTO QUARTO (numeroQuarto, id_setor, id_tipo_quarto) VALUES
('101', 1, 4), -- UTI / Box
('102', 1, 4), -- UTI / Box
('201', 2, 2), -- Enfermaria Clínica / Dupla
('202', 2, 3), -- Enfermaria Clínica / Coletiva
('301', 3, 1), -- Ala Cirúrgica / Apartamento
('401', 4, 2), -- Pediatria / Dupla
('501', 5, 1); -- Cardiologia / Apartamento

INSERT INTO LEITO (numeroLeito, id_quarto) VALUES
('101-A', 1),
('102-A', 2),
('201-A', 3),
('201-B', 3),
('202-A', 4),
('202-B', 4),
('301-A', 5),
('401-A', 6),
('401-B', 6),
('501-A', 7);

INSERT INTO INTERNACAO (motivoInternacao, dataEntrada, dataAlta, carater_internacao, forma_custeio, id_paciente, id_leito, id_medico) VALUES
('Infarto agudo do miocárdio', '2026-11-01 08:30:00', '2026-11-06 14:00:00', 'Emergencia', 'SUS', 5, 1, 1),
('Fratura exposta de fêmur após queda', '2026-11-03 19:15:00', '2026-11-10 11:30:00', 'Emergencia', 'Convenio', 3, 7, 2),
('Colecistectomia videolaparoscópica (retirada da vesícula)', '2026-11-05 07:00:00', '2026-11-07 16:45:00', 'Eletiva', 'Particular', 1, 7, 3),
('Pneumonia bacteriana aguda', '2026-11-10 22:10:00', '2026-11-15 10:00:00', 'Urgencia', 'SUS', 9, 3, 4),
('Crise convulsiva e investigação neurológica', '2026-11-12 03:40:00', '2026-11-16 15:20:00', 'Emergencia', 'Convenio', 6, 4, 5),
('Crise asmática grave', '2026-11-18 14:20:00', '2026-11-21 09:30:00', 'Urgencia', 'SUS', 4, 8, 6),
('Arritmia cardíaca para monitoramento', '2026-11-20 11:00:00', '2026-11-24 17:00:00', 'Urgencia', 'Convenio', 2, 10, 1),
('Apendicite aguda', '2026-11-25 02:15:00', '2026-11-28 13:10:00', 'Emergencia', 'SUS', 8, 5, 3),
('Acidente Vascular Cerebral (AVC) isquêmico', '2026-11-29 16:50:00', NULL, 'Emergencia', 'SUS', 7, 2, 5),
('Cirurgia ortopédica de ligamento cruzado', '2026-12-01 06:30:00', NULL, 'Eletiva', 'Particular', 10, 6, 2);