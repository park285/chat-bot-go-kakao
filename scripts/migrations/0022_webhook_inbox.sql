CREATE TABLE IF NOT EXISTS webhook_inbox (
    id BIGSERIAL PRIMARY KEY,
    message_id TEXT NOT NULL,
    ordering_key TEXT NOT NULL,
    payload JSONB NOT NULL,
    status TEXT NOT NULL DEFAULT 'pending',
    attempts INTEGER NOT NULL DEFAULT 0,
    available_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    claimed_at TIMESTAMPTZ,
    completed_at TIMESTAMPTZ,
    last_error TEXT NOT NULL DEFAULT '',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT webhook_inbox_message_id_not_blank CHECK (btrim(message_id) <> ''),
    CONSTRAINT webhook_inbox_ordering_key_not_blank CHECK (btrim(ordering_key) <> ''),
    CONSTRAINT webhook_inbox_payload_object CHECK (jsonb_typeof(payload) = 'object'),
    CONSTRAINT webhook_inbox_status_valid CHECK (status IN ('pending', 'processing', 'retry', 'succeeded', 'dead', 'stale')),
    CONSTRAINT webhook_inbox_attempts_nonnegative CHECK (attempts >= 0),
    CONSTRAINT webhook_inbox_message_id_unique UNIQUE (message_id)
);

CREATE INDEX IF NOT EXISTS idx_webhook_inbox_claim
    ON webhook_inbox (available_at, id)
    WHERE status IN ('pending', 'retry');

CREATE INDEX IF NOT EXISTS idx_webhook_inbox_processing_lease
    ON webhook_inbox (claimed_at, id)
    WHERE status = 'processing';

CREATE INDEX IF NOT EXISTS idx_webhook_inbox_ordering
    ON webhook_inbox (ordering_key, id)
    WHERE status IN ('pending', 'processing', 'retry');
