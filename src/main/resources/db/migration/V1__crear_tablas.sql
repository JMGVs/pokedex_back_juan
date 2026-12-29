CREATE TABLE entrenador (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre      VARCHAR(100) NOT NULL,
    ciudad      VARCHAR(100),
    descripcion VARCHAR(255),
    imagen_url  VARCHAR(500)
);

CREATE TABLE pokemon (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre        VARCHAR(100) NOT NULL,
    tipo          VARCHAR(30)  NOT NULL,
    descripcion   VARCHAR(255),
    imagen_url    VARCHAR(500),
    nivel         INTEGER NOT NULL CHECK (nivel BETWEEN 1 AND 100),
    hp            INTEGER NOT NULL DEFAULT 100 CHECK (hp BETWEEN 0 AND 100),
    fecha_captura DATE,
    entrenador_id BIGINT NOT NULL REFERENCES entrenador(id)
);