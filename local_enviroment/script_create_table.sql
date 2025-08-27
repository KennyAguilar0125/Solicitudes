CREATE TABLE tipo_prestamo
(
    id_tipo_prestamo CHAR(36)       NOT NULL DEFAULT (UUID()),
    nombre           VARCHAR(255)   NOT NULL,
    monto_minimo     DECIMAL(15, 4) NOT NULL,
    monto_maximo     DECIMAL(15, 4) NOT NULL,
    tasa_interes     DECIMAL(5, 2)  NOT NULL,
    PRIMARY KEY (id_tipo_prestamo)
);

CREATE TABLE estados
(
    id_estado   CHAR(36)     NOT NULL DEFAULT (UUID()),
    nombre      VARCHAR(255) NOT NULL,
    descripcion VARCHAR(255) NOT NULL,
    PRIMARY KEY (id_estado)
);


CREATE TABLE solicitud
(
    id_solicitud       CHAR(36)       NOT NULL DEFAULT (UUID()),
    numero_documento   VARCHAR(255)   NOT NULL,
    correo_electronico VARCHAR(255)   NOT NULL,
    monto              DECIMAL(15, 4) NOT NULL,
    plazo              INTEGER        NOT NULL,
    id_tipo_prestamo   CHAR(36)       NOT NULL DEFAULT (UUID()),
    id_estado          CHAR(36)       NOT NULL DEFAULT (UUID()),
    PRIMARY KEY (id_solicitud),
    UNIQUE (correo_electronico),
    UNIQUE (numero_documento),
    FOREIGN KEY (id_tipo_prestamo)  REFERENCES tipo_prestamo(id_tipo_prestamo),
    FOREIGN KEY (id_estado)          REFERENCES estados(id_estado)
);
