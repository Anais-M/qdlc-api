CREATE TABLE notification
(
    id           BIGINT AUTO_INCREMENT NOT NULL,
    recipient_id INT          NOT NULL,
    type         VARCHAR(40)  NOT NULL,
    message      VARCHAR(500) NOT NULL,
    is_read      BIT(1)       NOT NULL DEFAULT 0,
    created_at   datetime(6)           NULL,
    CONSTRAINT pk_notification PRIMARY KEY (id)
);

ALTER TABLE notification
    ADD CONSTRAINT FK_NOTIFICATION_ON_RECIPIENT FOREIGN KEY (recipient_id) REFERENCES user (id)
        ON DELETE CASCADE;
