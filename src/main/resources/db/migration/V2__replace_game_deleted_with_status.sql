-- Replace the boolean soft-delete flag with an explicit lifecycle status.
ALTER TABLE game
    ADD COLUMN status VARCHAR(20) NOT NULL DEFAULT 'OPEN';

-- Preserve any previously soft-deleted rows as cancelled.
UPDATE game SET status = 'CANCELLED' WHERE deleted = true;

ALTER TABLE game DROP COLUMN deleted;
