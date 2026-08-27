CREATE TABLE game_table
(
    id              BIGINT       NOT NULL AUTO_INCREMENT,
    name            VARCHAR(255) NOT NULL,
    max_players     INT          NOT NULL,
    organization_id BIGINT       NOT NULL,
    created_at      datetime(6),
    updated_at      datetime(6),
    PRIMARY KEY (id)
) ENGINE = InnoDB;

CREATE TABLE slot
(
    id            BIGINT      NOT NULL AUTO_INCREMENT,
    name          VARCHAR(255),
    start_at      time(6)     NOT NULL,
    end_at        time(6)     NOT NULL,
    day_of_week   VARCHAR(10) NOT NULL,
    game_table_id BIGINT      NOT NULL,
    created_at    datetime(6),
    updated_at    datetime(6),
    PRIMARY KEY (id)
) ENGINE = InnoDB;

ALTER TABLE game_table
    ADD CONSTRAINT FK_GAME_TABLE_ON_ORGANIZATION FOREIGN KEY (organization_id) REFERENCES organization (id);

ALTER TABLE slot
    ADD CONSTRAINT FK_SLOT_ON_GAME_TABLE FOREIGN KEY (game_table_id) REFERENCES game_table (id);

ALTER TABLE session
    ADD slot_id BIGINT NULL;

ALTER TABLE session
    ADD session_date date NULL;

ALTER TABLE session
    MODIFY location VARCHAR(255) NULL;

ALTER TABLE session
    ADD CONSTRAINT FK_SESSION_ON_SLOT FOREIGN KEY (slot_id) REFERENCES slot (id);

ALTER TABLE session
    ADD CONSTRAINT uq_session_slot_date UNIQUE (slot_id, session_date);
