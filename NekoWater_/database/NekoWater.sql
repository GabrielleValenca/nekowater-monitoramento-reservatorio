CREATE DATABASE monitoramento;
USE monitoramento;

CREATE TABLE reservatorio (
    id_reservatorio INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    capacidade INT NOT NULL,
    nivel_atual INT NOT NULL
);

CREATE TABLE historico_nivel (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_reservatorio INT NOT NULL,
    nivel INT NOT NULL,
    data_hora TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_reservatorio) REFERENCES reservatorio(id_reservatorio)
);
SELECT * FROM historico_nivel;


