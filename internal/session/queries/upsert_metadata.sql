-- summary는 읽는 코드가 없다. default 없는 nullable 열이라 NULL을 string으로 scan하는
-- 직전 binary의 rollback을 위해 열을 제거하기 전까지 새 행에 ''를 계속 기록한다.
INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq, preview, summary, turn_count, pinned, created_at, updated_at)
VALUES ($1, $2, $3, $4, $5, $6, '', $7, $8, $9, $10)
ON CONFLICT (session_id) DO UPDATE SET
    preview     = COALESCE(NULLIF(EXCLUDED.preview, ''), session_metadata.preview),
    turn_count  = EXCLUDED.turn_count,
    updated_at  = EXCLUDED.updated_at
