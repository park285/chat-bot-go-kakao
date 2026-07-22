-- 장기기억 저장·회상·capture 경로를 제거한다. 이 migration은 forward-only다.
DROP TABLE IF EXISTS memory_capture_runs;
DROP TABLE IF EXISTS memories;

ALTER TABLE IF EXISTS question_reply_outbox
    DROP COLUMN IF EXISTS capture_thread_id,
    DROP COLUMN IF EXISTS memory_enabled;

ALTER TABLE IF EXISTS user_preferences
    DROP COLUMN IF EXISTS memory_enabled;

-- pg_trgm은 memories 검색에만 사용되므로 마지막에 제거해 다른 의존성이 있으면 fail closed한다.
DROP EXTENSION IF EXISTS pg_trgm RESTRICT;
