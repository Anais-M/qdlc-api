CREATE TABLE registration
(
    id         BIGINT AUTO_INCREMENT NOT NULL,
    player_id  INT                   NOT NULL,
    game_id    BIGINT                NOT NULL,
    status     VARCHAR(20)           NOT NULL,
    created_at datetime(6)           NULL,
    updated_at datetime(6)           NULL,
    CONSTRAINT pk_registration PRIMARY KEY (id)
);

ALTER TABLE registration
    ADD CONSTRAINT FK_REGISTRATION_ON_GAME FOREIGN KEY (game_id) REFERENCES game (id);

ALTER TABLE registration
    ADD CONSTRAINT FK_REGISTRATION_ON_PLAYER FOREIGN KEY (player_id) REFERENCES user (id);

ALTER TABLE registration
    ADD CONSTRAINT uk_registration_player_game UNIQUE (player_id, game_id);
