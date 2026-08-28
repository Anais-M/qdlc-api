-- Organization assets: bookable game tables and their weekly slots
CREATE TABLE game_table
(
    id              BIGINT AUTO_INCREMENT NOT NULL,
    name            VARCHAR(255)          NOT NULL,
    max_players     INT                   NOT NULL,
    organization_id BIGINT                NOT NULL,
    created_at      datetime(6)           NULL,
    updated_at      datetime(6)           NULL,
    CONSTRAINT pk_game_table PRIMARY KEY (id)
);

ALTER TABLE game_table
    ADD CONSTRAINT FK_GAME_TABLE_ON_ORGANIZATION FOREIGN KEY (organization_id) REFERENCES organization (id);

CREATE TABLE slot
(
    id            BIGINT AUTO_INCREMENT NOT NULL,
    name          VARCHAR(255)          NULL,
    start_at      time(6)               NOT NULL,
    end_at        time(6)               NOT NULL,
    day_of_week   VARCHAR(10)           NOT NULL,
    game_table_id BIGINT                NOT NULL,
    created_at    datetime(6)           NULL,
    updated_at    datetime(6)           NULL,
    CONSTRAINT pk_slot PRIMARY KEY (id)
);

ALTER TABLE slot
    ADD CONSTRAINT FK_SLOT_ON_GAME_TABLE FOREIGN KEY (game_table_id) REFERENCES game_table (id);

ALTER TABLE game
    ADD min_players INT NOT NULL;

ALTER TABLE session
    ADD slot_id BIGINT NULL;

ALTER TABLE session
    ADD session_date date NULL;

ALTER TABLE session
    ADD status VARCHAR(20) NOT NULL;

ALTER TABLE session
    MODIFY location VARCHAR(255) NULL;

ALTER TABLE session
    ADD CONSTRAINT FK_SESSION_ON_SLOT FOREIGN KEY (slot_id) REFERENCES slot (id);

ALTER TABLE registration
    DROP FOREIGN KEY FK_REGISTRATION_ON_GAME;

ALTER TABLE registration
    ADD session_id BIGINT NOT NULL;

ALTER TABLE registration
    ADD CONSTRAINT FK_REGISTRATION_ON_SESSION FOREIGN KEY (session_id) REFERENCES session (id);

ALTER TABLE registration
    ADD CONSTRAINT uk_registration_player_session UNIQUE (player_id, session_id);

ALTER TABLE registration
    DROP INDEX uk_registration_player_game;

ALTER TABLE registration
    DROP COLUMN game_id;
