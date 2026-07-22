-- Run from psql with autocommit enabled.

CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_nickname_projection_user_history
    ON nickname_projection_events (
        room_id,
        user_id,
        created_at_ms DESC,
        source_log_id DESC
    );
