CREATE DATABASE sistema_gestao_fila_hospitalar; 
USE sistema_gestao_fila_hospitalar; 

CREATE TABLE paciente ( 
    id_paciente INTEGER PRIMARY KEY AUTO_INCREMENT, 
    nome_paciente VARCHAR(100) NOT NULL, 
    cpf_paciente VARCHAR(20) UNIQUE NOT NULL, 
    data_nascimento_paciente DATE NOT NULL,
    disponibilidade_paciente enum('Disponível para Triagem', 'Indisponível para Triagem') NOT NULL
); 

CREATE TABLE medico ( 
    id_medico INTEGER PRIMARY KEY AUTO_INCREMENT, 
    nome_medico VARCHAR(100) NOT NULL, 
    tipo_medico VARCHAR(50) NOT NULL 
); 

CREATE TABLE atendimento ( 
    id_atendimento INTEGER PRIMARY KEY AUTO_INCREMENT, 
    horario_chegada_atendimento DATETIME NOT NULL,
    horario_atendimento DATETIME, 
    sintomas_atendimento VARCHAR(100), 
    etapas_atendimento ENUM('Aguardando Triagem', 'Aguardando Médico', 'Finalizado') NOT NULL, 
    gravidade_atendimento ENUM('Vermelho','Laranja','Amarelo','Verde','Azul'), 
    conduta_medica VARCHAR(255),
    id_paciente INT NOT NULL, 
    id_medico INT, 
    FOREIGN KEY (id_paciente) REFERENCES paciente (id_paciente), 
    FOREIGN KEY (id_medico) REFERENCES medico (id_medico) 
); 

INSERT INTO paciente (nome_paciente, cpf_paciente, data_nascimento_paciente, disponibilidade_paciente) VALUES
('Carlos Silva', '123.456.789-00', '1985-05-20', 'Disponível para Triagem'),
('Maria Oliveira', '222.333.444-55', '1990-08-10', 'Indisponível para Triagem'),
('João Santos', '333.444.555-66', '1975-11-25', 'Disponível para Triagem'),
('Fernanda Lima', '444.555.666-77', '2000-02-14', 'Indisponível para Triagem'),
('Paula Souza', '666.777.888-99', '1995-12-30', 'Indisponível para Triagem');

INSERT INTO medico (nome_medico, tipo_medico) VALUES
('Dr. Paulo Mendes', 'Pediatra'),
('Dra. Juliana Castro', 'Ortopedista'),
('Dr. Fernando Rocha', 'Cardiologista'),
('Dra. Camila Alves', 'Ginecologista'),
('Dr. Rodrigo Peixoto', 'Clínico Geral');

INSERT INTO atendimento (horario_chegada_atendimento, horario_atendimento, sintomas_atendimento, etapas_atendimento, gravidade_atendimento, id_paciente, id_medico) VALUES
('2026-08-15 14:00:00', '2026-08-15 14:10:00', 'Febre alta e tosse constante', 'Aguardando Médico', 'Amarelo', 1, NULL),
('2026-08-15 14:15:00', '2026-08-15 14:35:00', 'Dor lombar moderada', 'Aguardando Médico', 'Verde', 2, NULL),
('2026-08-15 14:50:00', NULL, NULL, 'Aguardando Triagem', NULL, 3, NULL),
('2026-08-15 10:00:00', '2026-08-15 10:20:00', 'Deslocado o tornozelo', 'Finalizado', 'Azul', 4, 2),
('2026-08-15 15:00:00', '2026-08-15 15:05:00', 'Corte profundo no braço com sangramento', 'Aguardando Médico', 'Laranja', 5, NULL);