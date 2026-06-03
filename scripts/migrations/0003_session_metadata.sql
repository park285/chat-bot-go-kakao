-- 출처: internal/session/metadata_repo.go DDL
CREATE TABLE IF NOT EXISTS session_metadata (
    session_id  TEXT        PRIMARY KEY,
    room_id     TEXT        NOT NULL,
    user_id     TEXT        NOT NULL,
    thread_id   TEXT        NOT NULL DEFAULT '',
    seq         INT         NOT NULL,
    preview     TEXT,
    summary     TEXT,
    turn_count  INT         NOT NULL DEFAULT 0,
    pinned      BOOLEAN     NOT NULL DEFAULT false,
    model       TEXT        NOT NULL DEFAULT '',
    temperature DOUBLE PRECISION,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (room_id, user_id, seq)
);

CREATE INDEX IF NOT EXISTS idx_session_meta_user
    ON session_metadata (room_id, user_id, updated_at DESC);

CREATE INDEX IF NOT EXISTS idx_session_meta_pinned
    ON session_metadata (room_id, user_id) WHERE pinned = true;
