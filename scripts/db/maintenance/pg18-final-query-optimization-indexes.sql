-- pg18-final-query-optimization-indexes.sql
-- Run from psql with autocommit enabled.

CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_scope_room_updated
    ON memories (
        scope_key,
        room_id,
        updated_at DESC
    );

CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_updated_at_id
    ON memories (
        updated_at,
        id
    );

CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_nickname_projection_user_history
    ON nickname_projection_events (
        room_id,
        user_id,
        created_at_ms DESC,
        source_log_id DESC
    );
