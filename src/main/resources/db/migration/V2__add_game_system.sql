CREATE TABLE game_system
(
    id            BIGINT AUTO_INCREMENT NOT NULL,
    name          VARCHAR(255)          NOT NULL,
    `description` VARCHAR(200)          NULL,
    CONSTRAINT pk_gamesystem PRIMARY KEY (id)
);

ALTER TABLE game_system
    ADD CONSTRAINT uc_gamesystem_name UNIQUE (name);

INSERT INTO game_system (name) VALUES ('Autre'), ('Donjons et Dragons'), ('Pathfinder'), ('L''Appel de Cthulhu'),  ('Vampire: La Mascarade');

ALTER TABLE game
    ADD COLUMN game_system_id  BIGINT NULL;

UPDATE game SET game_system_id = (SELECT id FROM game_system WHERE name = 'Autre');

ALTER TABLE game
    MODIFY game_system_id BIGINT NOT NULL;

ALTER TABLE game
    ADD CONSTRAINT fk_game_system FOREIGN KEY (game_system_id) REFERENCES game_system (id);