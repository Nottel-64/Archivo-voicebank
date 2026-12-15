SET NAMES utf8mb4;   -- para que las tildes y la ñ se guarden bien
USE voicebank;

-- Una sola tabla para ambos subtipos (Vocaloid y Utauloid).
-- La columna "tipo" indica cuál es; las columnas propias de cada subtipo
-- quedan en NULL cuando no corresponden.
CREATE TABLE IF NOT EXISTS voicebank (
                                         id                    INT          NOT NULL AUTO_INCREMENT,
                                         tipo                  VARCHAR(10)  NOT NULL,
    nombre                VARCHAR(100) NOT NULL,
    max_octavas           DOUBLE       NOT NULL,
    min_octavas           DOUBLE       NOT NULL,
    -- Solo Utauloid
    ultima_update         INT          NULL,
    tiene_copyright       BOOLEAN      NULL,
    -- Solo Vocaloid
    tiene_demo            BOOLEAN      NULL,
    se_puede_prereservar  BOOLEAN      NULL,

    PRIMARY KEY (id),

    -- Las mismas reglas del modelo, también protegidas en la base
    CONSTRAINT chk_vb_tipo   CHECK (tipo IN ('VOCALOID', 'UTAULOID')),
    CONSTRAINT chk_vb_nombre CHECK (CHAR_LENGTH(TRIM(nombre)) > 0),
    CONSTRAINT chk_vb_max    CHECK (max_octavas BETWEEN 1.5 AND 3.5),
    CONSTRAINT chk_vb_min    CHECK (min_octavas BETWEEN 1.5 AND 3.5),
    CONSTRAINT chk_vb_rango  CHECK (min_octavas <= max_octavas),

    -- Cada subtipo debe traer sus datos y no los del otro
    CONSTRAINT chk_vb_vocaloid CHECK (
                                         tipo <> 'VOCALOID' OR (
                                         tiene_demo IS NOT NULL AND se_puede_prereservar IS NOT NULL
                                         AND ultima_update IS NULL AND tiene_copyright IS NULL)
    ),
    CONSTRAINT chk_vb_utauloid CHECK (
                                         tipo <> 'UTAULOID' OR (
                                         ultima_update IS NOT NULL AND tiene_copyright IS NOT NULL
                                         AND tiene_demo IS NULL AND se_puede_prereservar IS NULL)
    )
    ) ENGINE = InnoDB;

-- Fila de prueba (el INSERT va DESPUÉS de crear la tabla completa)
INSERT INTO voicebank (tipo, nombre, max_octavas, min_octavas, tiene_demo, se_puede_prereservar)
VALUES ('VOCALOID', 'Prueba Vocaloid', 3.0, 2.0, TRUE, FALSE);

-- Docker le da al usuario de la app TODOS los permisos sobre "voicebank"
-- (incluso DROP TABLE). Se los recortamos a lo que la app realmente usa.
REVOKE ALL PRIVILEGES ON voicebank.* FROM 'voicebank_user'@'%';
GRANT SELECT, INSERT, UPDATE, DELETE ON voicebank.* TO 'voicebank_user'@'%';
