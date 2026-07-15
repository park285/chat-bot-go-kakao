CREATE TABLE IF NOT EXISTS mention_digest_claims (
    id TEXT PRIMARY KEY,
    room_id TEXT NOT NULL,
    target_user_id TEXT NOT NULL,
    return_message_id TEXT NOT NULL,
    reply_thread_id TEXT NOT NULL,
    reply_thread_scope INTEGER NOT NULL DEFAULT 2,
    returned_at TIMESTAMPTZ NOT NULL,
    state TEXT NOT NULL DEFAULT 'preparing',
    markdown_body TEXT,
    body_sha256 TEXT,
    remaining_count INTEGER NOT NULL DEFAULT 0,
    attempts INTEGER NOT NULL DEFAULT 0,
    last_attempt_at TIMESTAMPTZ,
    completed_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT mention_digest_claims_id_sha256 CHECK (id ~ '^[0-9a-f]{64}$'),
    CONSTRAINT mention_digest_claims_room_id_numeric CHECK (room_id ~ '^[1-9][0-9]*$'),
    CONSTRAINT mention_digest_claims_target_user_id_not_blank CHECK (btrim(target_user_id) <> ''),
    CONSTRAINT mention_digest_claims_return_message_id_numeric CHECK (return_message_id ~ '^[1-9][0-9]*$'),
    CONSTRAINT mention_digest_claims_reply_thread_id_numeric CHECK (reply_thread_id ~ '^[1-9][0-9]*$'),
    CONSTRAINT mention_digest_claims_reply_thread_scope_valid CHECK (reply_thread_scope = 2),
    CONSTRAINT mention_digest_claims_state_valid CHECK (state IN ('preparing', 'ready', 'delivered', 'failed')),
    CONSTRAINT mention_digest_claims_remaining_count_nonnegative CHECK (remaining_count >= 0),
    CONSTRAINT mention_digest_claims_attempts_nonnegative CHECK (attempts >= 0),
    CONSTRAINT mention_digest_claims_body_size CHECK (markdown_body IS NULL OR char_length(markdown_body) <= 15000),
    CONSTRAINT mention_digest_claims_body_hash_valid CHECK (body_sha256 IS NULL OR body_sha256 ~ '^[0-9a-f]{64}$'),
    CONSTRAINT mention_digest_claims_state_consistent CHECK (
        (state = 'preparing' AND markdown_body IS NULL AND body_sha256 IS NULL AND completed_at IS NULL)
        OR (state = 'ready' AND markdown_body IS NOT NULL AND body_sha256 IS NOT NULL AND completed_at IS NULL)
        OR (state = 'delivered' AND markdown_body IS NOT NULL AND body_sha256 IS NOT NULL AND completed_at IS NOT NULL)
        OR (state = 'failed' AND completed_at IS NOT NULL AND (
            (markdown_body IS NULL AND body_sha256 IS NULL)
            OR (markdown_body IS NOT NULL AND body_sha256 IS NOT NULL)
        ))
    ),
    CONSTRAINT mention_digest_claims_return_unique UNIQUE (room_id, target_user_id, return_message_id)
);

CREATE UNIQUE INDEX IF NOT EXISTS idx_mention_digest_claims_one_active
    ON mention_digest_claims (room_id, target_user_id)
    WHERE state IN ('preparing', 'ready');

CREATE INDEX IF NOT EXISTS idx_mention_digest_claims_active_return
    ON mention_digest_claims (return_message_id, state);

CREATE INDEX IF NOT EXISTS idx_mention_digest_claims_completed
    ON mention_digest_claims (completed_at, id)
    WHERE completed_at IS NOT NULL;

CREATE TABLE IF NOT EXISTS mention_inbox_items (
    id BIGSERIAL PRIMARY KEY,
    room_id TEXT NOT NULL,
    target_user_id TEXT NOT NULL,
    source_message_id TEXT NOT NULL,
    sender_user_id TEXT NOT NULL,
    sender_name_snapshot TEXT NOT NULL DEFAULT '',
    mentioned_at TIMESTAMPTZ NOT NULL,
    state TEXT NOT NULL DEFAULT 'pending',
    claim_id TEXT REFERENCES mention_digest_claims(id) ON DELETE RESTRICT,
    resolution_reason TEXT NOT NULL DEFAULT '',
    consumed_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT mention_inbox_items_room_id_numeric CHECK (room_id ~ '^[1-9][0-9]*$'),
    CONSTRAINT mention_inbox_items_target_user_id_not_blank CHECK (btrim(target_user_id) <> ''),
    CONSTRAINT mention_inbox_items_source_message_id_numeric CHECK (source_message_id ~ '^[1-9][0-9]*$'),
    CONSTRAINT mention_inbox_items_sender_user_id_not_blank CHECK (btrim(sender_user_id) <> ''),
    CONSTRAINT mention_inbox_items_sender_name_snapshot_size CHECK (char_length(sender_name_snapshot) <= 80),
    CONSTRAINT mention_inbox_items_state_valid CHECK (state IN ('pending', 'claimed', 'delivered', 'ignored')),
    CONSTRAINT mention_inbox_items_resolution_reason_valid CHECK (resolution_reason IN ('', 'recent_return', 'expired', 'delivered', 'permanent_failure')),
    CONSTRAINT mention_inbox_items_state_consistent CHECK (
        (state = 'pending' AND claim_id IS NULL AND consumed_at IS NULL AND resolution_reason = '')
        OR (state = 'claimed' AND claim_id IS NOT NULL AND consumed_at IS NULL AND resolution_reason = '')
        OR (state = 'delivered' AND claim_id IS NOT NULL AND consumed_at IS NOT NULL AND resolution_reason = 'delivered')
        OR (state = 'ignored' AND claim_id IS NULL AND consumed_at IS NOT NULL AND resolution_reason IN ('recent_return', 'expired', 'permanent_failure'))
    ),
    CONSTRAINT mention_inbox_items_source_unique UNIQUE (room_id, target_user_id, source_message_id)
);

CREATE INDEX IF NOT EXISTS idx_mention_inbox_items_pending
    ON mention_inbox_items (room_id, target_user_id, mentioned_at, id)
    WHERE state = 'pending';

CREATE INDEX IF NOT EXISTS idx_mention_inbox_items_claim
    ON mention_inbox_items (claim_id, mentioned_at, id)
    WHERE claim_id IS NOT NULL;

CREATE INDEX IF NOT EXISTS idx_mention_inbox_items_consumed
    ON mention_inbox_items (consumed_at, id)
    WHERE consumed_at IS NOT NULL;
