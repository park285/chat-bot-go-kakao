-- 관리 차트에는 대화 본문·사용자·방·credential·endpoint를 저장하지 않습니다.
CREATE TABLE IF NOT EXISTS admin_ai_observations (
    id uuid PRIMARY KEY,
    provider text NOT NULL CHECK (length(provider) BETWEEN 1 AND 128),
    model text NOT NULL CHECK (length(model) BETWEEN 1 AND 128),
    operation text NOT NULL CHECK (length(operation) BETWEEN 1 AND 128),
    started_at timestamptz NOT NULL,
    duration_ms bigint NOT NULL CHECK (duration_ms BETWEEN 0 AND 86400000),
    outcome text NOT NULL CHECK (outcome IN ('succeeded', 'failed', 'canceled', 'unknown')),
    usage_reported boolean NOT NULL,
    input_tokens bigint NOT NULL CHECK (input_tokens >= 0),
    output_tokens bigint NOT NULL CHECK (output_tokens >= 0),
    cached_input_tokens bigint NOT NULL CHECK (cached_input_tokens BETWEEN 0 AND input_tokens),
    cache_write_tokens bigint NOT NULL CHECK (cache_write_tokens >= 0),
    reasoning_output_tokens bigint NOT NULL CHECK (reasoning_output_tokens BETWEEN 0 AND output_tokens),
    estimated_cost_nanousd bigint CHECK (estimated_cost_nanousd >= 0),
    cost_complete boolean NOT NULL,
    price_version text NOT NULL,
    search_requests bigint NOT NULL CHECK (search_requests >= 0),
    CHECK (NOT cost_complete OR estimated_cost_nanousd IS NOT NULL)
);
CREATE INDEX IF NOT EXISTS idx_admin_ai_observations_started ON admin_ai_observations (started_at);
