-- writer를 중지하고 active inbox를 drain한 뒤에만 적용한다. 운영 실행은 별도 승인 대상이다.
-- ledger 기록도 같은 transaction에 넣어 apply 성공/별도 ledger 기록 실패 사이의 재실행을 막는다.
DO $cutover$
BEGIN
    LOCK TABLE webhook_inbox IN ACCESS EXCLUSIVE MODE;
    IF EXISTS (SELECT 1 FROM schema_migrations WHERE filename = '0041_irisdurable_inbox.sql') THEN
        RETURN;
    END IF;
    IF EXISTS (SELECT 1 FROM webhook_inbox WHERE status IN ('pending', 'processing', 'retry')) THEN
        RAISE EXCEPTION 'pgstore cutover requires stopped writer and drained webhook inbox';
    END IF;
    IF EXISTS (SELECT 1 FROM webhook_inbox WHERE payload <> '{}'::jsonb OR completed_at IS NULL) THEN
        RAISE EXCEPTION 'pgstore cutover requires scrubbed terminal payload and original completion time';
    END IF;
    IF to_regclass('public.iris_webhook_inbox') IS NOT NULL
       OR to_regclass('public.chatbot_webhook_inbox_metadata') IS NOT NULL THEN
        RAISE EXCEPTION 'pgstore cutover refuses pre-existing destination without its migration receipt';
    END IF;

    CREATE TABLE iris_webhook_inbox (
        id bigserial PRIMARY KEY,
        scope text NOT NULL,
        message_id text NOT NULL,
        ordering_key text NOT NULL,
        payload jsonb NOT NULL,
        status text NOT NULL DEFAULT 'pending',
        attempts integer NOT NULL DEFAULT 0,
        available_at timestamptz NOT NULL DEFAULT now(),
        claim_token text,
        lease_until timestamptz,
        terminal_at timestamptz,
        terminal_reason text,
        created_at timestamptz NOT NULL DEFAULT now(),
        updated_at timestamptz NOT NULL DEFAULT now(),
        CONSTRAINT uq_iris_webhook_inbox_identity UNIQUE (scope, message_id),
        CONSTRAINT chk_iris_webhook_inbox_message_id CHECK (length(btrim(message_id)) > 0),
        CONSTRAINT chk_iris_webhook_inbox_ordering_key CHECK (length(btrim(ordering_key)) > 0),
        CONSTRAINT chk_iris_webhook_inbox_payload CHECK (jsonb_typeof(payload) = 'object'),
        CONSTRAINT chk_iris_webhook_inbox_attempts CHECK (attempts >= 0),
        CONSTRAINT chk_iris_webhook_inbox_status CHECK (status IN ('pending', 'processing', 'completed', 'manual_review')),
        CONSTRAINT chk_iris_webhook_inbox_terminal_reason CHECK (
            (status = 'manual_review' AND length(btrim(coalesce(terminal_reason, ''))) > 0)
            OR (status = 'completed' AND (terminal_reason IS NULL OR length(btrim(terminal_reason)) > 0))
            OR (status NOT IN ('manual_review', 'completed') AND terminal_reason IS NULL)
        ),
        CONSTRAINT chk_iris_webhook_inbox_lease CHECK (
            (status = 'pending' AND claim_token IS NULL AND lease_until IS NULL AND terminal_at IS NULL)
            OR (status = 'processing' AND claim_token IS NOT NULL AND lease_until IS NOT NULL AND terminal_at IS NULL)
            OR (status IN ('completed', 'manual_review') AND claim_token IS NULL AND lease_until IS NULL AND terminal_at IS NOT NULL)
        ),
        CONSTRAINT chatbot_inbox_scope CHECK (scope = 'chatbotgo'),
        CONSTRAINT chatbot_inbox_terminal_payload CHECK (status NOT IN ('completed', 'manual_review') OR payload = '{}'::jsonb)
    );
    CREATE INDEX idx_iris_webhook_inbox_claim ON iris_webhook_inbox (scope, available_at, created_at, id)
        WHERE status IN ('pending', 'processing');
    CREATE INDEX idx_iris_webhook_inbox_head ON iris_webhook_inbox (scope, ordering_key, created_at, id)
        WHERE status IN ('pending', 'processing');
    CREATE INDEX idx_iris_webhook_inbox_prune ON iris_webhook_inbox (scope, terminal_at, id) WHERE status = 'completed';
    CREATE INDEX idx_iris_webhook_inbox_prune_manual_review ON iris_webhook_inbox (scope, terminal_at, id) WHERE status = 'manual_review';
    CREATE INDEX idx_iris_webhook_inbox_lease ON iris_webhook_inbox (scope, lease_until, id) WHERE status = 'processing';
    CREATE INDEX idx_iris_webhook_inbox_pending_age ON iris_webhook_inbox (scope, created_at, id) WHERE status = 'pending';
    CREATE INDEX idx_chatbot_inbox_backlog ON iris_webhook_inbox (scope, status, created_at)
        INCLUDE (terminal_at, attempts, id) WHERE status IN ('pending', 'processing', 'manual_review');

    CREATE TABLE chatbot_webhook_inbox_metadata (
        inbox_id bigint PRIMARY KEY REFERENCES iris_webhook_inbox(id) ON DELETE CASCADE,
        traceparent text,
        last_error text NOT NULL DEFAULT '',
        -- generic pending 상태와 분리된 관측 정보다. 미실행 반환은 재시도 대기로 세지 않는다.
        retry_scheduled boolean NOT NULL DEFAULT false,
        resolved_at timestamptz,
        resolved_by text,
        resolution_disposition text,
        CONSTRAINT chatbot_inbox_resolution_consistent CHECK (
            (resolved_at IS NULL AND resolved_by IS NULL AND resolution_disposition IS NULL)
            OR (resolved_at IS NOT NULL AND resolved_by IS NOT NULL AND resolution_disposition IS NOT NULL
                AND resolved_by = btrim(resolved_by, E' \t\n\r\f\013')
                AND length(resolved_by) BETWEEN 1 AND 128 AND resolution_disposition = 'closed_without_replay')
        )
    );

    CREATE INDEX idx_chatbot_inbox_retry ON chatbot_webhook_inbox_metadata (inbox_id) WHERE retry_scheduled;

    INSERT INTO iris_webhook_inbox (id, scope, message_id, ordering_key, payload, status, attempts,
        available_at, terminal_at, terminal_reason, created_at, updated_at)
    SELECT id, 'chatbotgo', message_id,
        ordering_key || ':' || coalesce(ordering_partition, ordering_key), '{}',
        CASE WHEN status = 'dead' THEN 'manual_review' ELSE 'completed' END, attempts,
        available_at, completed_at,
        CASE WHEN status = 'dead' THEN coalesce(nullif(btrim(last_error), ''), 'legacy dead')
             WHEN status = 'stale' THEN 'inbox age exceeded' ELSE NULL END,
        created_at, updated_at
    FROM webhook_inbox;
    INSERT INTO chatbot_webhook_inbox_metadata (inbox_id, traceparent, last_error, resolved_at, resolved_by, resolution_disposition)
    SELECT id, traceparent, last_error, resolved_at, resolved_by, resolution_disposition FROM webhook_inbox;
    PERFORM setval(pg_get_serial_sequence('iris_webhook_inbox', 'id'),
        coalesce((SELECT max(id) FROM iris_webhook_inbox), 1), EXISTS (SELECT 1 FROM iris_webhook_inbox));

    CREATE FUNCTION check_chatbot_inbox_resolution() RETURNS trigger LANGUAGE plpgsql AS $resolution$
    BEGIN
        IF NEW.resolved_at IS NOT NULL THEN
            -- 종단 상태 변경과 resolution 작성의 write skew를 막는다.
            PERFORM id FROM iris_webhook_inbox WHERE id = NEW.inbox_id FOR UPDATE;
        END IF;
        IF NEW.resolved_at IS NOT NULL AND NOT EXISTS (
            SELECT 1 FROM iris_webhook_inbox WHERE id = NEW.inbox_id AND status = 'manual_review'
        ) THEN
            RAISE EXCEPTION 'inbox resolution requires manual_review'
                USING ERRCODE = '23514', CONSTRAINT = 'chatbot_inbox_resolution_consistent';
        END IF;
        RETURN NEW;
    END
    $resolution$;
    CREATE TRIGGER chatbot_inbox_resolution_guard BEFORE INSERT OR UPDATE
        ON chatbot_webhook_inbox_metadata FOR EACH ROW EXECUTE FUNCTION check_chatbot_inbox_resolution();
    CREATE FUNCTION check_chatbot_inbox_resolved_state() RETURNS trigger LANGUAGE plpgsql AS $resolved$
    BEGIN
        IF NEW.status <> 'manual_review' AND EXISTS (
            SELECT 1 FROM chatbot_webhook_inbox_metadata WHERE inbox_id = NEW.id AND resolved_at IS NOT NULL
        ) THEN
            RAISE EXCEPTION 'resolved inbox must remain manual_review'
                USING ERRCODE = '23514', CONSTRAINT = 'chatbot_inbox_resolution_consistent';
        END IF;
        RETURN NEW;
    END
    $resolved$;
    CREATE TRIGGER chatbot_inbox_resolved_state_guard BEFORE UPDATE
        ON iris_webhook_inbox FOR EACH ROW EXECUTE FUNCTION check_chatbot_inbox_resolved_state();

    -- 실패한 old binary 재기동도 이 테이블에 새 수신을 기록할 수 없어야 한다.
    CREATE FUNCTION reject_retired_webhook_inbox_write() RETURNS trigger LANGUAGE plpgsql AS $guard$
    BEGIN
        RAISE EXCEPTION 'webhook_inbox is retired; pgstore cutover forbids old writers';
    END
    $guard$;
    CREATE TRIGGER webhook_inbox_retired_write_guard BEFORE INSERT OR UPDATE OR DELETE OR TRUNCATE
        ON webhook_inbox FOR EACH STATEMENT EXECUTE FUNCTION reject_retired_webhook_inbox_write();

    INSERT INTO schema_migrations (filename) VALUES ('0041_irisdurable_inbox.sql');
END
$cutover$;
