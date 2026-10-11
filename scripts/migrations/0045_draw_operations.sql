-- 이미지 원본이나 프롬프트 없이 실행/예약 증거만 보존한다.
CREATE TABLE IF NOT EXISTS draw_operations (
    message_id text PRIMARY KEY CHECK (message_id <> ''),
    room_id text NOT NULL CHECK (room_id <> ''),
    user_id text NOT NULL CHECK (user_id <> ''),
    session_id text NOT NULL,
    thread_id text NOT NULL,
    thread_scope integer NOT NULL,
    quota_date date NOT NULL,
    charged boolean NOT NULL,
    remaining integer NOT NULL,
    state text NOT NULL CHECK (state IN ('reserved', 'provider_started', 'handoff_completed', 'failed', 'outcome_unknown', 'released')),
    claim_token text NOT NULL CHECK (claim_token <> ''),
    claim_expires_at timestamptz NOT NULL,
    created_at timestamptz NOT NULL DEFAULT now(),
    updated_at timestamptz NOT NULL DEFAULT now(),
    terminal_reason text NOT NULL DEFAULT '',
    terminal_at timestamptz,
    CHECK ((state IN ('reserved', 'provider_started')) = (terminal_at IS NULL))
);
CREATE INDEX IF NOT EXISTS draw_operations_expired ON draw_operations (claim_expires_at) WHERE state IN ('reserved', 'provider_started');
CREATE INDEX IF NOT EXISTS draw_operations_unresolved_quota ON draw_operations (user_id, quota_date) WHERE charged AND state IN ('reserved', 'provider_started', 'outcome_unknown');
CREATE INDEX IF NOT EXISTS draw_operations_terminal ON draw_operations (terminal_at) WHERE state IN ('handoff_completed', 'failed', 'released');
