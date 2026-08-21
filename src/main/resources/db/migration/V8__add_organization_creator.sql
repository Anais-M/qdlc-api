
ALTER TABLE organization
    ADD COLUMN status VARCHAR(20) NOT NULL,
    ADD COLUMN created_by_id INT NOT NULL;

ALTER TABLE organization
    ADD CONSTRAINT FK_ORGANIZATION_ON_CREATED_BY
        FOREIGN KEY (created_by_id) REFERENCES user (id);

