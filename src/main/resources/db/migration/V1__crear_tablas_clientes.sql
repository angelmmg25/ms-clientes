CREATE TABLE clientes (
                          id_cliente BIGINT AUTO_INCREMENT PRIMARY KEY,
                          nombre VARCHAR(100) NOT NULL,
                          rut VARCHAR(20) NOT NULL UNIQUE,
                          email VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE fidelizaciones (
                                id_fidelizacion BIGINT AUTO_INCREMENT PRIMARY KEY,
                                puntos_acumulados INT NOT NULL,
                                id_cliente BIGINT NOT NULL UNIQUE,

                                CONSTRAINT fk_fidelizacion_cliente
                                    FOREIGN KEY (id_cliente)
                                        REFERENCES clientes(id_cliente)
                                        ON DELETE CASCADE
);