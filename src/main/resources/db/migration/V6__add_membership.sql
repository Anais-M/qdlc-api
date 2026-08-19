CREATE TABLE membership
(
    id                   BIGINT AUTO_INCREMENT NOT NULL,
    status               VARCHAR(20)  NOT NULL,
    status_reason        VARCHAR(500)          NULL,
    status_changed_by_id INT                   NULL,
    status_changed_at    datetime(6)           NULL,
    user_id              INT          NOT NULL,
    organization_id      BIGINT       NOT NULL,
    created_at           datetime(6)           NULL,
    updated_at           datetime(6)           NULL,
    CONSTRAINT pk_membership PRIMARY KEY (id)
);

CREATE TABLE membership_role
(
    id            BIGINT AUTO_INCREMENT NOT NULL,
    membership_id BIGINT      NOT NULL,
    `role`        VARCHAR(20) NOT NULL,
    granted_at    datetime(6)           NULL,
    granted_by_id INT                   NULL,
    CONSTRAINT pk_membership_role PRIMARY KEY (id)
);

ALTER TABLE membership
    ADD CONSTRAINT FK_MEMBERSHIP_ON_ORGANIZATION FOREIGN KEY (organization_id) REFERENCES `organization` (id);

ALTER TABLE membership
    ADD CONSTRAINT FK_MEMBERSHIP_ON_USER FOREIGN KEY (user_id) REFERENCES user (id);

ALTER TABLE membership
    ADD CONSTRAINT FK_MEMBERSHIP_ON_STATUS_CHANGED_BY FOREIGN KEY (status_changed_by_id) REFERENCES user (id);

ALTER TABLE membership
    ADD CONSTRAINT uq_membership_user_org UNIQUE (user_id, organization_id);

ALTER TABLE membership_role
    ADD CONSTRAINT fk_membership_role_on_membership FOREIGN KEY (membership_id) REFERENCES membership (id);

ALTER TABLE membership_role
    ADD CONSTRAINT fk_membership_role_on_granted_by FOREIGN KEY (granted_by_id) REFERENCES user (id);

ALTER TABLE membership_role
    ADD CONSTRAINT uq_membership_role UNIQUE (membership_id, `role`);
