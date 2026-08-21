CREATE TABLE `organization`
(
    id            BIGINT AUTO_INCREMENT NOT NULL,
    name          VARCHAR(255) NOT NULL,
    `description` VARCHAR(255) NULL,
    city          VARCHAR(255) NOT NULL,
    contact       VARCHAR(255) NOT NULL,
    created_at    datetime(6)           NULL,
    updated_at    datetime(6)           NULL,
    CONSTRAINT pk_organization PRIMARY KEY (id)
);

ALTER TABLE organization
    ADD CONSTRAINT uc_name UNIQUE (name);