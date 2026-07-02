-- 출처: internal/bot/profile/nickname_projection.go nicknameProjectionDDL
CREATE TABLE IF NOT EXISTS nickname_projection_sync_state (
    room_id                 TEXT        PRIMARY KEY,
    as_of_source_log_id     BIGINT      NOT NULL DEFAULT 0,
    iris_head_source_log_id BIGINT      NOT NULL DEFAULT 0,
    complete                BOOLEAN     NOT NULL DEFAULT false,
    built_at                TIMESTAMPTZ NOT NULL DEFAULT now(),
    expires_at              TIMESTAMPTZ NOT NULL DEFAULT now(),
    status                  TEXT        NOT NULL DEFAULT '',
    last_error              TEXT        NOT NULL DEFAULT ''
);

CREATE TABLE IF NOT EXISTS nickname_projection_events (
    room_id               TEXT   NOT NULL,
    source_log_id         BIGINT NOT NULL,
    user_id               TEXT   NOT NULL,
    previous_display_name TEXT   NOT NULL DEFAULT '',
    current_display_name  TEXT   NOT NULL DEFAULT '',
    created_at_ms         BIGINT NOT NULL DEFAULT 0,
    PRIMARY KEY (room_id, source_log_id)
);

CREATE INDEX IF NOT EXISTS idx_nickname_projection_previous
    ON nickname_projection_events (room_id, previous_display_name, source_log_id DESC);

CREATE INDEX IF NOT EXISTS idx_nickname_projection_current
    ON nickname_projection_events (room_id, current_display_name, source_log_id DESC);

CREATE TABLE IF NOT EXISTS nickname_projection_negative_queries (
    room_id       TEXT        NOT NULL,
    query         TEXT        NOT NULL,
    observed_head BIGINT      NOT NULL DEFAULT 0,
    expires_at    TIMESTAMPTZ NOT NULL,
    PRIMARY KEY (room_id, query)
);
