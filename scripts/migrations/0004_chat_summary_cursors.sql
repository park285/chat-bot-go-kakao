-- 출처: internal/bot/chatstats/cursor_postgres.go chatSummaryCursorDDL + chatSummaryCursorUserScopeMigrationDDL
CREATE TABLE IF NOT EXISTS chat_summary_cursors (
    room_id         TEXT        NOT NULL,
    user_id         TEXT        NOT NULL DEFAULT '',
    thread_id       TEXT        NOT NULL DEFAULT '',
    last_message_id BIGINT      NOT NULL,
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    PRIMARY KEY (room_id, user_id, thread_id)
);

ALTER TABLE chat_summary_cursors
ADD COLUMN IF NOT EXISTS user_id TEXT NOT NULL DEFAULT '';

DO $$
DECLARE
    pk_name    TEXT;
    pk_columns TEXT[];
BEGIN
    SELECT c.conname, array_agg(a.attname ORDER BY u.ordinality)
      INTO pk_name, pk_columns
      FROM pg_constraint c
      JOIN unnest(c.conkey) WITH ORDINALITY AS u(attnum, ordinality) ON TRUE
      JOIN pg_attribute a ON a.attrelid = c.conrelid AND a.attnum = u.attnum
     WHERE c.conrelid = 'chat_summary_cursors'::regclass
       AND c.contype = 'p'
     GROUP BY c.conname;

    IF pk_name IS NOT NULL AND pk_columns IS DISTINCT FROM ARRAY['room_id', 'user_id', 'thread_id'] THEN
        EXECUTE format('ALTER TABLE chat_summary_cursors DROP CONSTRAINT %I', pk_name);
    END IF;

    IF NOT EXISTS (
        SELECT 1
          FROM pg_constraint c
         WHERE c.conrelid = 'chat_summary_cursors'::regclass
           AND c.contype = 'p'
    ) THEN
        ALTER TABLE chat_summary_cursors
        ADD PRIMARY KEY (room_id, user_id, thread_id);
    END IF;
END $$;
