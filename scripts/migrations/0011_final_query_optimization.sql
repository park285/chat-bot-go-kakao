-- 0011_final_query_optimization.sql
-- Session sequence counter schema and backfill.

CREATE TABLE IF NOT EXISTS session_sequence_counters (
    room_id  TEXT NOT NULL,
    user_id  TEXT NOT NULL,
    next_seq INT  NOT NULL,
    PRIMARY KEY (room_id, user_id)
);

-- 쌍 단위 가드: 전역 NOT EXISTS면 유실된 쌍이 재생성되지 않아 NextSeq가 낮은 seq를 재발급 → UNIQUE(room_id,user_id,seq) 충돌.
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
WHERE NOT EXISTS (
    SELECT 1
    FROM session_sequence_counters c
    WHERE c.room_id = session_metadata.room_id
      AND c.user_id = session_metadata.user_id
)
GROUP BY room_id, user_id
ON CONFLICT (room_id, user_id)
DO UPDATE SET
    next_seq = GREATEST(
        session_sequence_counters.next_seq,
        EXCLUDED.next_seq
    );
