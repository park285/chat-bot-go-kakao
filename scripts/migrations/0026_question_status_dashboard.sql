ALTER TABLE user_preferences
    ADD COLUMN IF NOT EXISTS thread_replies_enabled BOOLEAN NOT NULL DEFAULT true;

CREATE TABLE IF NOT EXISTS ai_usage_ledger (
    canonical_message_id TEXT PRIMARY KEY,
    user_id TEXT NOT NULL,
    used_date DATE NOT NULL,
    token_count BIGINT NOT NULL,
    state TEXT NOT NULL DEFAULT 'pending',
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT ai_usage_ledger_message_id_not_blank CHECK (btrim(canonical_message_id) <> ''),
    CONSTRAINT ai_usage_ledger_user_id_not_blank CHECK (btrim(user_id) <> ''),
    CONSTRAINT ai_usage_ledger_token_count_positive CHECK (token_count > 0),
    CONSTRAINT ai_usage_ledger_state_valid CHECK (state IN ('pending', 'delivered'))
);

CREATE INDEX IF NOT EXISTS idx_ai_usage_ledger_user_date
    ON ai_usage_ledger (user_id, used_date) INCLUDE (token_count);

CREATE INDEX IF NOT EXISTS idx_ai_usage_ledger_retention
    ON ai_usage_ledger (used_date, canonical_message_id);

ALTER TABLE ai_usage_ledger ADD COLUMN IF NOT EXISTS state TEXT NOT NULL DEFAULT 'pending';
ALTER TABLE ai_usage_ledger DROP CONSTRAINT IF EXISTS ai_usage_ledger_state_valid;
ALTER TABLE ai_usage_ledger ADD CONSTRAINT ai_usage_ledger_state_valid CHECK (state IN ('pending', 'delivered'));

CREATE TABLE IF NOT EXISTS question_reply_outbox (
    canonical_message_id TEXT PRIMARY KEY,
    user_id TEXT NOT NULL,
    room_id TEXT NOT NULL,
    thread_id TEXT NOT NULL,
    thread_scope INTEGER NOT NULL,
    client_request_id TEXT NOT NULL,
    active_session_id TEXT NOT NULL DEFAULT '',
    session_thread_id TEXT NOT NULL DEFAULT '',
    capture_thread_id TEXT NOT NULL DEFAULT '',
    memory_enabled BOOLEAN NOT NULL DEFAULT false,
    reply_text TEXT NOT NULL,
    storage_text TEXT NOT NULL,
    input_tokens BIGINT NOT NULL,
    output_tokens BIGINT NOT NULL,
    total_tokens BIGINT NOT NULL,
    cached_input_tokens BIGINT NOT NULL,
    reasoning_output_tokens BIGINT NOT NULL,
    model TEXT NOT NULL,
    state TEXT NOT NULL DEFAULT 'staged',
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    delivered_at TIMESTAMPTZ,
    terminal_at TIMESTAMPTZ,
    CONSTRAINT question_reply_outbox_message_id_not_blank CHECK (btrim(canonical_message_id) <> ''),
    CONSTRAINT question_reply_outbox_user_id_not_blank CHECK (btrim(user_id) <> ''),
    CONSTRAINT question_reply_outbox_room_id_not_blank CHECK (btrim(room_id) <> ''),
    CONSTRAINT question_reply_outbox_client_request_id_not_blank CHECK (btrim(client_request_id) <> ''),
    CONSTRAINT question_reply_outbox_thread_scope_nonnegative CHECK (thread_scope >= 0),
    CONSTRAINT question_reply_outbox_reply_not_blank CHECK (btrim(reply_text) <> ''),
    CONSTRAINT question_reply_outbox_tokens_nonnegative CHECK (
        input_tokens >= 0 AND output_tokens >= 0 AND total_tokens >= 0
        AND cached_input_tokens >= 0 AND reasoning_output_tokens >= 0
    ),
    CONSTRAINT question_reply_outbox_state_valid CHECK (state IN ('staged', 'delivered', 'blocked', 'finalized', 'canceled')),
    CONSTRAINT question_reply_outbox_delivery_time_consistent CHECK (
        (state IN ('staged', 'blocked', 'canceled') AND delivered_at IS NULL)
        OR (state IN ('delivered', 'finalized') AND delivered_at IS NOT NULL)
    ),
    CONSTRAINT question_reply_outbox_terminal_time_consistent CHECK (
        (state IN ('staged', 'delivered') AND terminal_at IS NULL)
        OR (state IN ('blocked', 'finalized', 'canceled') AND terminal_at IS NOT NULL)
    )
);

ALTER TABLE question_reply_outbox ADD COLUMN IF NOT EXISTS active_session_id TEXT NOT NULL DEFAULT '';
ALTER TABLE question_reply_outbox ADD COLUMN IF NOT EXISTS session_thread_id TEXT NOT NULL DEFAULT '';
ALTER TABLE question_reply_outbox ADD COLUMN IF NOT EXISTS capture_thread_id TEXT NOT NULL DEFAULT '';
ALTER TABLE question_reply_outbox ADD COLUMN IF NOT EXISTS memory_enabled BOOLEAN NOT NULL DEFAULT false;
ALTER TABLE question_reply_outbox ADD COLUMN IF NOT EXISTS terminal_at TIMESTAMPTZ;

UPDATE question_reply_outbox
SET terminal_at = COALESCE(terminal_at, delivered_at, created_at)
WHERE state = 'blocked' AND terminal_at IS NULL;

ALTER TABLE question_reply_outbox DROP CONSTRAINT IF EXISTS question_reply_outbox_state_valid;
ALTER TABLE question_reply_outbox DROP CONSTRAINT IF EXISTS question_reply_outbox_delivery_time_consistent;
ALTER TABLE question_reply_outbox DROP CONSTRAINT IF EXISTS question_reply_outbox_terminal_time_consistent;

UPDATE question_reply_outbox
SET state = 'canceled'
WHERE state = 'cancelled';

ALTER TABLE question_reply_outbox
    ADD CONSTRAINT question_reply_outbox_state_valid
    CHECK (state IN ('staged', 'delivered', 'blocked', 'finalized', 'canceled'));
ALTER TABLE question_reply_outbox
    ADD CONSTRAINT question_reply_outbox_delivery_time_consistent CHECK (
        (state IN ('staged', 'blocked', 'canceled') AND delivered_at IS NULL)
        OR (state IN ('delivered', 'finalized') AND delivered_at IS NOT NULL)
    );
ALTER TABLE question_reply_outbox
    ADD CONSTRAINT question_reply_outbox_terminal_time_consistent CHECK (
        (state IN ('staged', 'delivered') AND terminal_at IS NULL)
        OR (state IN ('blocked', 'finalized', 'canceled') AND terminal_at IS NOT NULL)
    );

CREATE INDEX IF NOT EXISTS idx_question_reply_outbox_retention
    ON question_reply_outbox (created_at, canonical_message_id);

CREATE INDEX IF NOT EXISTS idx_question_reply_outbox_terminal_retention
    ON question_reply_outbox (terminal_at, canonical_message_id)
    WHERE terminal_at IS NOT NULL;

CREATE INDEX IF NOT EXISTS idx_question_reply_outbox_active_retention
    ON question_reply_outbox (created_at, canonical_message_id)
    WHERE state IN ('staged', 'delivered');

CREATE TABLE IF NOT EXISTS session_deletion_tombstones (
    session_id TEXT PRIMARY KEY,
    state TEXT NOT NULL DEFAULT 'deleting',
    deleted_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT session_deletion_tombstones_session_id_not_blank CHECK (btrim(session_id) <> ''),
    CONSTRAINT session_deletion_tombstones_state_valid CHECK (state IN ('deleting', 'deleted'))
);

ALTER TABLE session_deletion_tombstones ADD COLUMN IF NOT EXISTS state TEXT NOT NULL DEFAULT 'deleting';
UPDATE session_deletion_tombstones AS tombstone
SET state = 'deleted'
WHERE state = 'deleting'
  AND NOT EXISTS (SELECT 1 FROM session_metadata WHERE session_id = tombstone.session_id);
ALTER TABLE session_deletion_tombstones DROP CONSTRAINT IF EXISTS session_deletion_tombstones_state_valid;
ALTER TABLE session_deletion_tombstones
    ADD CONSTRAINT session_deletion_tombstones_state_valid CHECK (state IN ('deleting', 'deleted'));

CREATE INDEX IF NOT EXISTS idx_session_deletion_tombstones_retention
    ON session_deletion_tombstones (deleted_at, session_id);

CREATE TABLE IF NOT EXISTS session_turn_applications (
    session_id TEXT NOT NULL REFERENCES session_metadata(session_id) ON DELETE CASCADE,
    canonical_message_id TEXT PRIMARY KEY,
    applied_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT session_turn_applications_session_id_not_blank CHECK (btrim(session_id) <> ''),
    CONSTRAINT session_turn_applications_message_id_not_blank CHECK (btrim(canonical_message_id) <> '')
);

CREATE INDEX IF NOT EXISTS idx_session_turn_applications_session_id
    ON session_turn_applications (session_id);

CREATE INDEX IF NOT EXISTS idx_session_turn_applications_retention
    ON session_turn_applications (applied_at, canonical_message_id);

CREATE TABLE IF NOT EXISTS memory_capture_runs (
    capture_id TEXT PRIMARY KEY,
    scope_key TEXT NOT NULL,
    room_id TEXT NOT NULL,
    user_id TEXT NOT NULL,
    thread_id TEXT NOT NULL,
    record_count INTEGER NOT NULL,
    completed_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT memory_capture_runs_capture_id_not_blank CHECK (btrim(capture_id) <> ''),
    CONSTRAINT memory_capture_runs_scope_key_not_blank CHECK (btrim(scope_key) <> ''),
    CONSTRAINT memory_capture_runs_room_id_not_blank CHECK (btrim(room_id) <> ''),
    CONSTRAINT memory_capture_runs_record_count_nonnegative CHECK (record_count >= 0)
);

ALTER TABLE memory_capture_runs ADD COLUMN IF NOT EXISTS scope_key TEXT NOT NULL DEFAULT '';
ALTER TABLE memory_capture_runs ADD COLUMN IF NOT EXISTS room_id TEXT NOT NULL DEFAULT '';
ALTER TABLE memory_capture_runs ADD COLUMN IF NOT EXISTS user_id TEXT NOT NULL DEFAULT '';
ALTER TABLE memory_capture_runs ADD COLUMN IF NOT EXISTS thread_id TEXT NOT NULL DEFAULT '';
ALTER TABLE memory_capture_runs ADD COLUMN IF NOT EXISTS record_count INTEGER NOT NULL DEFAULT 0;
ALTER TABLE memory_capture_runs ADD COLUMN IF NOT EXISTS completed_at TIMESTAMPTZ NOT NULL DEFAULT now();

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM pg_constraint
        WHERE conrelid = 'memory_capture_runs'::regclass
          AND conname = 'memory_capture_runs_pkey'
          AND contype = 'p'
    ) THEN
        ALTER TABLE memory_capture_runs
            ADD CONSTRAINT memory_capture_runs_pkey PRIMARY KEY (capture_id);
    END IF;
END
$$;

ALTER TABLE memory_capture_runs DROP CONSTRAINT IF EXISTS memory_capture_runs_capture_id_not_blank;
ALTER TABLE memory_capture_runs DROP CONSTRAINT IF EXISTS memory_capture_runs_scope_key_not_blank;
ALTER TABLE memory_capture_runs DROP CONSTRAINT IF EXISTS memory_capture_runs_room_id_not_blank;
ALTER TABLE memory_capture_runs DROP CONSTRAINT IF EXISTS memory_capture_runs_record_count_nonnegative;
ALTER TABLE memory_capture_runs ADD CONSTRAINT memory_capture_runs_capture_id_not_blank CHECK (btrim(capture_id) <> '');
ALTER TABLE memory_capture_runs ADD CONSTRAINT memory_capture_runs_scope_key_not_blank CHECK (btrim(scope_key) <> '');
ALTER TABLE memory_capture_runs ADD CONSTRAINT memory_capture_runs_room_id_not_blank CHECK (btrim(room_id) <> '');
ALTER TABLE memory_capture_runs ADD CONSTRAINT memory_capture_runs_record_count_nonnegative CHECK (record_count >= 0);

CREATE INDEX IF NOT EXISTS idx_memory_capture_runs_retention
    ON memory_capture_runs (completed_at, capture_id);
