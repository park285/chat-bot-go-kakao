-- 0011_final_query_optimization.sql
-- Final PostgreSQL query optimization for CBGK memory recall, nickname projection,
-- and concurrent-safe session sequence allocation.
--
-- IMPORTANT:
-- CREATE INDEX CONCURRENTLY must be applied outside an explicit transaction block.

CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_scope_room_updated
    ON memories (
        scope_key,
        room_id,
        updated_at DESC
    );

CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_search_doc_trgm
    ON memories
    USING gin (
        (
            coalesce(title, '') || E'\n' ||
            coalesce(summary, '') || E'\n' ||
            coalesce(body, '')
        ) gin_trgm_ops
    );

CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_nickname_projection_user_history
    ON nickname_projection_events (
        room_id,
        user_id,
        created_at_ms DESC,
        source_log_id DESC
    );

CREATE TABLE IF NOT EXISTS session_sequence_counters (
    room_id  TEXT NOT NULL,
    user_id  TEXT NOT NULL,
    next_seq INT  NOT NULL,
    PRIMARY KEY (room_id, user_id)
);

INSERT INTO session_sequence_counters (
    room_id,
    user_id,
    next_seq
)
SELECT
    room_id,
    user_id,
    COALESCE(MAX(seq), 0) + 1 AS next_seq
FROM session_metadata
GROUP BY room_id, user_id
ON CONFLICT (room_id, user_id)
DO UPDATE SET
    next_seq = GREATEST(
        session_sequence_counters.next_seq,
        EXCLUDED.next_seq
    );
