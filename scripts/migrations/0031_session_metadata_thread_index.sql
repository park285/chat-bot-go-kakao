-- thread_id는 NOT NULL DEFAULT ''(0003)라 IS NOT NULL partial은 전행 포함이고,
-- <> '' partial은 generic plan이 `thread_id = $n`에서 predicate를 증명 못 해 미사용이 된다.
-- 두 함정 모두 피해 무조건 full 인덱스로 둔다.
CREATE INDEX IF NOT EXISTS idx_session_meta_thread
    ON session_metadata (room_id, user_id, thread_id);
