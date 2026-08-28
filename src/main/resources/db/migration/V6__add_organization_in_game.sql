ALTER TABLE game
    ADD organization_id BIGINT NULL;

ALTER TABLE game
    ADD CONSTRAINT FK_GAME_ON_ORGANIZATION FOREIGN KEY (organization_id) REFERENCES `organization` (id);