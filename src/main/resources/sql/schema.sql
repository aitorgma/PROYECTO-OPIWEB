-- ==========================================================
-- TABLA: categoria
-- ==========================================================
CREATE TABLE  IF NOT EXISTS categoria (
    categoria_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE
);


-- ==========================================================
-- TABLA: provincia
-- ==========================================================
CREATE TABLE  IF NOT EXISTS provincia (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    comunidad_id BIGINT NOT NULL,
    CONSTRAINT fk_provincia_comunidad
        FOREIGN KEY (comunidad_id)
        REFERENCES comunidad_autonoma(comunidad_id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

-- ==========================================================
-- TABLA: usuario
-- ==========================================================
CREATE TABLE  IF NOT EXISTS Usuario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    primer_apellido VARCHAR(100) NOT NULL,
    segundo_apellido VARCHAR(100) NOT NULL,
    dni CHAR(9) NOT NULL UNIQUE,
    fecha_nacimiento DATE NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    provincia_id BIGINT NOT NULL,
    rol VARCHAR(50),
    CONSTRAINT fk_user_provincia
        FOREIGN KEY (provincia_id)
        REFERENCES provincia(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);
