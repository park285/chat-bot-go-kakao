DROP TABLE IF EXISTS memory_capture_runs;
DROP TABLE IF EXISTS memories;

ALTER TABLE IF EXISTS question_reply_outbox
    DROP COLUMN IF EXISTS capture_thread_id,
    DROP COLUMN IF EXISTS memory_enabled;

ALTER TABLE IF EXISTS user_preferences
    DROP COLUMN IF EXISTS memory_enabled;

DROP EXTENSION IF EXISTS pg_trgm;
