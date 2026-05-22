CREATE DATABASE IF NOT EXISTS db_LocadoraVeiculos;

USE db_LocadoraVeiculos;

CREATE TABLE IF NOT EXISTS Locacoes (
    ID INT PRIMARY KEY AUTO_INCREMENT NOT NULL,
    TipoVeiculo VARCHAR(20) NOT NULL,
    ModeloVeiculo VARCHAR(80) NOT NULL,
    Cliente VARCHAR(80) NOT NULL,
    Funcionario VARCHAR(80) NOT NULL,
    QuantidadeDias INT NOT NULL,
    ValorDiaria DOUBLE NOT NULL,
    OrcamentoFinal DOUBLE NOT NULL
);

SELECT * FROM Locacoes;

INSERT INTO Locacoes
    (TipoVeiculo, ModeloVeiculo, Cliente, Funcionario, QuantidadeDias, ValorDiaria, OrcamentoFinal)
VALUES
    ('Carro', 'Fiat Argo', 'Maria Silva', 'Joao Souza', 3, 120.00, 360.00);
