CREATE TABLE conta (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       titular VARCHAR(100),
                       saldo DECIMAL(10,2)
);

INSERT INTO conta (titular, saldo) VALUES ('Ana Souza', 1500.00);
INSERT INTO conta (titular, saldo) VALUES ('Bruno Lima', 320.50);