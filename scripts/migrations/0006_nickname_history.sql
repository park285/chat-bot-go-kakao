-- 출처: internal/bot/profile/nickname_repo_postgres.go nicknameHistoryDDL
CREATE TABLE IF NOT EXISTS nickname_history (
    room_id      TEXT        NOT NULL,
    user_id      TEXT        NOT NULL,
    old_nickname TEXT        NOT NULL DEFAULT '',
    new_nickname TEXT        NOT NULL DEFAULT '',
    event_ts     BIGINT      NOT NULL,
    changed_at   TIMESTAMPTZ NOT NULL,
    created_at   TIMESTAMPTZ NOT NULL DEFAULT now(),
    PRIMARY KEY (room_id, user_id, event_ts, old_nickname, new_nickname)
);

ALTER TABLE nickname_history
    ADD COLUMN IF NOT EXISTS previous_display_name TEXT NOT NULL DEFAULT '';

ALTER TABLE nickname_history
    ADD COLUMN IF NOT EXISTS current_display_name TEXT NOT NULL DEFAULT '';

ALTER TABLE nickname_history
    ADD COLUMN IF NOT EXISTS source_log_id BIGINT;

ALTER TABLE nickname_history
    ADD COLUMN IF NOT EXISTS created_at_ms BIGINT NOT NULL DEFAULT 0;

CREATE INDEX IF NOT EXISTS idx_nickname_history_user_changed
    ON nickname_history (room_id, user_id, changed_at DESC);

CREATE INDEX IF NOT EXISTS idx_nickname_history_old_nickname
    ON nickname_history (room_id, old_nickname);

CREATE INDEX IF NOT EXISTS idx_nickname_history_new_nickname
    ON nickname_history (room_id, new_nickname);

CREATE UNIQUE INDEX IF NOT EXISTS idx_nickname_history_room_source_log
    ON nickname_history (room_id, source_log_id)
    WHERE source_log_id IS NOT NULL;
