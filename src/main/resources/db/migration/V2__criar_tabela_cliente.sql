CREATE TABLE cliente (
                         id    BIGINT AUTO_INCREMENT PRIMARY KEY,
                         nome  VARCHAR(100),
                         email VARCHAR(150),
                         cpf   VARCHAR(11)
);

INSERT INTO cliente (nome, email, cpf) VALUES ('Maria Alves', 'maria@email.com', '12345678901');