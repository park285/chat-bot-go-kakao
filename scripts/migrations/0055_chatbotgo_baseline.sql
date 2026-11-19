SET LOCAL search_path = pg_catalog, public;
SET LOCAL check_function_bodies = false;

CREATE FUNCTION public.bind_explicit_session_thread(requested_room_id text, requested_user_id text, requested_thread_id text, requested_session_id text) RETURNS boolean
    LANGUAGE plpgsql
    AS $$
DECLARE
    normalized_room_id    TEXT := btrim(requested_room_id);
    normalized_user_id    TEXT := btrim(requested_user_id);
    normalized_thread_id  TEXT := btrim(requested_thread_id);
    normalized_session_id TEXT := btrim(requested_session_id);
    created               BOOLEAN;
    replaced_count        INTEGER;
    promoted_count        INTEGER;
BEGIN
    IF coalesce(normalized_room_id, '') = '' OR coalesce(normalized_user_id, '') = '' OR
       coalesce(normalized_thread_id, '') = '' OR coalesce(normalized_session_id, '') = '' THEN
        RAISE EXCEPTION 'session thread binding identity is incomplete'
            USING ERRCODE = '22023';
    END IF;

    PERFORM pg_advisory_xact_lock(
        hashtextextended('question-reply-session:' || normalized_session_id, 0)
    );
    PERFORM pg_advisory_xact_lock(
        hashtextextended(
            'session-thread-owner:' || normalized_room_id || chr(31) || normalized_user_id,
            0
        )
    );

    DELETE FROM session_thread_bindings
    WHERE room_id = normalized_room_id
      AND user_id = normalized_user_id
      AND thread_id = normalized_thread_id
      AND binding_kind = 'implicit_reply';

    GET DIAGNOSTICS replaced_count = ROW_COUNT;

    created := bind_session_thread(
        normalized_room_id,
        normalized_user_id,
        normalized_thread_id,
        normalized_session_id
    );

    UPDATE session_thread_bindings
    SET binding_kind = 'explicit_load'
    WHERE room_id = normalized_room_id
      AND user_id = normalized_user_id
      AND thread_id = normalized_thread_id
      AND session_id = normalized_session_id
      AND binding_kind <> 'explicit_load';

    GET DIAGNOSTICS promoted_count = ROW_COUNT;

    RETURN created OR replaced_count > 0 OR promoted_count > 0;
END
$$;

CREATE FUNCTION public.bind_question_reply_thread() RETURNS trigger
    LANGUAGE plpgsql
    AS $$
BEGIN
    IF btrim(NEW.active_session_id) <> '' AND btrim(NEW.thread_id) <> '' THEN
        PERFORM bind_session_thread(
            NEW.room_id,
            NEW.user_id,
            NEW.thread_id,
            NEW.active_session_id
        );
    END IF;

    RETURN NEW;
END
$$;

CREATE FUNCTION public.bind_session_thread(requested_room_id text, requested_user_id text, requested_thread_id text, requested_session_id text) RETURNS boolean
    LANGUAGE sql
    AS $$
    SELECT bind_session_thread_internal(
        requested_room_id,
        requested_user_id,
        requested_thread_id,
        requested_session_id
    )
$$;

CREATE FUNCTION public.bind_session_thread_internal(requested_room_id text, requested_user_id text, requested_thread_id text, requested_session_id text, requested_bound_at timestamp with time zone DEFAULT now()) RETURNS boolean
    LANGUAGE plpgsql
    AS $$
DECLARE
    normalized_room_id    TEXT := btrim(requested_room_id);
    normalized_user_id    TEXT := btrim(requested_user_id);
    normalized_thread_id  TEXT := btrim(requested_thread_id);
    normalized_session_id TEXT := btrim(requested_session_id);
    existing_session_id   TEXT;
    exact_session_id      TEXT;
    binding_count         INTEGER;
    evicted_count         INTEGER;
BEGIN
    IF normalized_room_id = '' OR normalized_user_id = '' OR
       normalized_thread_id = '' OR normalized_session_id = '' THEN
        RAISE EXCEPTION 'session thread binding identity is incomplete'
            USING ERRCODE = '22023';
    END IF;

    PERFORM pg_advisory_xact_lock(
        hashtextextended('question-reply-session:' || normalized_session_id, 0)
    );

    PERFORM pg_advisory_xact_lock(
        hashtextextended(
            'session-thread-owner:' || normalized_room_id || chr(31) || normalized_user_id,
            0
        )
    );

    PERFORM 1
    FROM session_metadata AS metadata
    WHERE metadata.room_id = normalized_room_id
      AND metadata.user_id = normalized_user_id
      AND metadata.session_id = normalized_session_id
      AND NOT EXISTS (
          SELECT 1
          FROM session_deletion_tombstones AS tombstone
          WHERE tombstone.session_id = normalized_session_id
            AND tombstone.state IN ('deleting', 'deleted')
      )
    FOR KEY SHARE;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'session thread binding owner is unavailable'
            USING ERRCODE = 'PTB02';
    END IF;

    SELECT metadata.session_id
    INTO exact_session_id
    FROM session_metadata AS metadata
    WHERE metadata.room_id = normalized_room_id
      AND metadata.user_id = normalized_user_id
      AND metadata.thread_id = normalized_thread_id
    ORDER BY metadata.updated_at DESC, metadata.seq DESC
    LIMIT 1;

    IF FOUND THEN
        IF exact_session_id = normalized_session_id THEN
            RETURN false;
        END IF;

        RAISE EXCEPTION 'session thread binding conflicts with exact metadata'
            USING ERRCODE = 'PTB01';
    END IF;

    SELECT binding.session_id
    INTO existing_session_id
    FROM session_thread_bindings AS binding
    WHERE binding.room_id = normalized_room_id
      AND binding.user_id = normalized_user_id
      AND binding.thread_id = normalized_thread_id;

    IF FOUND THEN
        IF existing_session_id = normalized_session_id THEN
            RETURN false;
        END IF;

        RAISE EXCEPTION 'session thread binding conflicts with an existing owner'
            USING ERRCODE = 'PTB01';
    END IF;

    SELECT count(binding.thread_id)
    INTO binding_count
    FROM session_thread_bindings AS binding
    WHERE binding.room_id = normalized_room_id
      AND binding.user_id = normalized_user_id;

    IF binding_count >= 200 THEN
        DELETE FROM session_thread_bindings AS victim
        USING (
            SELECT binding.thread_id
            FROM session_thread_bindings AS binding
            WHERE binding.room_id = normalized_room_id
              AND binding.user_id = normalized_user_id
            ORDER BY binding.created_at, binding.thread_id
            LIMIT (binding_count - 199)
        ) AS oldest
        WHERE victim.room_id = normalized_room_id
          AND victim.user_id = normalized_user_id
          AND victim.thread_id = oldest.thread_id;

        GET DIAGNOSTICS evicted_count = ROW_COUNT;
        RAISE LOG 'session thread binding cap eviction: room=%, user=%, evicted=%',
            normalized_room_id, normalized_user_id, evicted_count;
    END IF;

    INSERT INTO session_thread_bindings (room_id, user_id, thread_id, session_id, created_at)
    VALUES (
        normalized_room_id,
        normalized_user_id,
        normalized_thread_id,
        normalized_session_id,
        requested_bound_at
    );

    RETURN true;
END
$$;

CREATE FUNCTION public.check_chatbot_inbox_resolution() RETURNS trigger
    LANGUAGE plpgsql
    AS $$
    BEGIN
        IF NEW.resolved_at IS NOT NULL THEN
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
    $$;

CREATE FUNCTION public.check_chatbot_inbox_resolved_state() RETURNS trigger
    LANGUAGE plpgsql
    AS $$
    BEGIN
        IF NEW.status <> 'manual_review' AND EXISTS (
            SELECT 1 FROM chatbot_webhook_inbox_metadata WHERE inbox_id = NEW.id AND resolved_at IS NOT NULL
        ) THEN
            RAISE EXCEPTION 'resolved inbox must remain manual_review'
                USING ERRCODE = '23514', CONSTRAINT = 'chatbot_inbox_resolution_consistent';
        END IF;
        RETURN NEW;
    END
    $$;

CREATE FUNCTION public.guard_session_metadata_thread() RETURNS trigger
    LANGUAGE plpgsql
    AS $$
DECLARE
    existing_session_id TEXT;
BEGIN
    IF TG_OP = 'UPDATE' THEN
        RAISE EXCEPTION 'session metadata thread_id is immutable'
            USING ERRCODE = '55000';
    END IF;

    IF btrim(NEW.thread_id) = '' THEN
        RETURN NEW;
    END IF;

    PERFORM pg_advisory_xact_lock(
        hashtextextended(
            'session-thread-owner:' || btrim(NEW.room_id) || chr(31) || btrim(NEW.user_id),
            0
        )
    );

    DELETE FROM session_thread_bindings AS binding
    WHERE binding.room_id = btrim(NEW.room_id)
      AND binding.user_id = btrim(NEW.user_id)
      AND binding.thread_id = btrim(NEW.thread_id)
      AND binding.binding_kind = 'implicit_reply';

    SELECT binding.session_id
    INTO existing_session_id
    FROM session_thread_bindings AS binding
    WHERE binding.room_id = btrim(NEW.room_id)
      AND binding.user_id = btrim(NEW.user_id)
      AND binding.thread_id = btrim(NEW.thread_id)
      AND binding.binding_kind = 'explicit_load'
    LIMIT 1;

    IF FOUND AND existing_session_id <> btrim(NEW.session_id) THEN
        RAISE EXCEPTION 'session metadata thread conflicts with an existing explicit binding'
            USING ERRCODE = 'PTB01';
    END IF;

    SELECT metadata.session_id
    INTO existing_session_id
    FROM session_metadata AS metadata
    WHERE metadata.room_id = btrim(NEW.room_id)
      AND metadata.user_id = btrim(NEW.user_id)
      AND metadata.thread_id = btrim(NEW.thread_id)
      AND metadata.session_id <> btrim(NEW.session_id)
    LIMIT 1;

    IF FOUND THEN
        RAISE EXCEPTION 'session metadata thread conflicts with exact metadata'
            USING ERRCODE = 'PTB01';
    END IF;

    RETURN NEW;
END
$$;

CREATE FUNCTION public.set_mention_digest_first_attempt_at() RETURNS trigger
    LANGUAGE plpgsql
    AS $$
BEGIN
    IF NEW.attempts > 0 AND NEW.first_attempt_at IS NULL THEN
        NEW.first_attempt_at := COALESCE(NEW.last_attempt_at, NEW.updated_at, CURRENT_TIMESTAMP);
    END IF;

    RETURN NEW;
END;
$$;

CREATE TABLE public.admin_ai_observations (
    id uuid NOT NULL,
    provider text NOT NULL,
    model text NOT NULL,
    operation text NOT NULL,
    started_at timestamp with time zone NOT NULL,
    duration_ms bigint NOT NULL,
    outcome text NOT NULL,
    usage_reported boolean NOT NULL,
    input_tokens bigint NOT NULL,
    output_tokens bigint NOT NULL,
    cached_input_tokens bigint NOT NULL,
    cache_write_tokens bigint NOT NULL,
    reasoning_output_tokens bigint NOT NULL,
    estimated_cost_nanousd bigint,
    cost_complete boolean NOT NULL,
    price_version text NOT NULL,
    search_requests bigint NOT NULL,
    billing jsonb DEFAULT '{}'::jsonb NOT NULL,
    CONSTRAINT admin_ai_observations_billing_check CHECK ((jsonb_typeof(billing) = 'object'::text)),
    CONSTRAINT admin_ai_observations_cache_write_tokens_check CHECK ((cache_write_tokens >= 0)),
    CONSTRAINT admin_ai_observations_check CHECK (((cached_input_tokens >= 0) AND (cached_input_tokens <= input_tokens))),
    CONSTRAINT admin_ai_observations_check1 CHECK (((reasoning_output_tokens >= 0) AND (reasoning_output_tokens <= output_tokens))),
    CONSTRAINT admin_ai_observations_check2 CHECK (((NOT cost_complete) OR (estimated_cost_nanousd IS NOT NULL))),
    CONSTRAINT admin_ai_observations_duration_ms_check CHECK (((duration_ms >= 0) AND (duration_ms <= 86400000))),
    CONSTRAINT admin_ai_observations_estimated_cost_nanousd_check CHECK ((estimated_cost_nanousd >= 0)),
    CONSTRAINT admin_ai_observations_input_tokens_check CHECK ((input_tokens >= 0)),
    CONSTRAINT admin_ai_observations_model_check CHECK (((length(model) >= 1) AND (length(model) <= 128))),
    CONSTRAINT admin_ai_observations_operation_check CHECK (((length(operation) >= 1) AND (length(operation) <= 128))),
    CONSTRAINT admin_ai_observations_outcome_check CHECK ((outcome = ANY (ARRAY['succeeded'::text, 'failed'::text, 'canceled'::text, 'unknown'::text]))),
    CONSTRAINT admin_ai_observations_output_tokens_check CHECK ((output_tokens >= 0)),
    CONSTRAINT admin_ai_observations_provider_check CHECK (((length(provider) >= 1) AND (length(provider) <= 128))),
    CONSTRAINT admin_ai_observations_search_requests_check CHECK ((search_requests >= 0))
);

CREATE TABLE public.ai_usage_ledger (
    canonical_message_id text NOT NULL,
    user_id text NOT NULL,
    used_date date NOT NULL,
    token_count bigint NOT NULL,
    state text DEFAULT 'pending'::text NOT NULL,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    CONSTRAINT ai_usage_ledger_message_id_not_blank CHECK ((btrim(canonical_message_id) <> ''::text)),
    CONSTRAINT ai_usage_ledger_state_valid CHECK ((state = ANY (ARRAY['pending'::text, 'delivered'::text]))),
    CONSTRAINT ai_usage_ledger_token_count_positive CHECK ((token_count > 0)),
    CONSTRAINT ai_usage_ledger_user_id_not_blank CHECK ((btrim(user_id) <> ''::text))
);

CREATE TABLE public.chat_summary_cursors (
    room_id text NOT NULL,
    user_id text DEFAULT ''::text NOT NULL,
    thread_id text DEFAULT ''::text NOT NULL,
    last_message_id bigint NOT NULL,
    updated_at timestamp with time zone DEFAULT now() NOT NULL
);

CREATE TABLE public.chatbot_webhook_inbox_metadata (
    inbox_id bigint NOT NULL,
    last_error text DEFAULT ''::text NOT NULL,
    retry_scheduled boolean DEFAULT false NOT NULL,
    resolved_at timestamp with time zone,
    resolved_by text,
    resolution_disposition text,
    CONSTRAINT chatbot_inbox_resolution_consistent CHECK ((((resolved_at IS NULL) AND (resolved_by IS NULL) AND (resolution_disposition IS NULL)) OR ((resolved_at IS NOT NULL) AND (resolved_by IS NOT NULL) AND (resolution_disposition IS NOT NULL) AND (resolved_by = btrim(resolved_by, E' \t\n\r\f\013'::text)) AND ((length(resolved_by) >= 1) AND (length(resolved_by) <= 128)) AND (resolution_disposition = 'closed_without_replay'::text))))
);

CREATE TABLE public.draw_operations (
    message_id text NOT NULL,
    room_id text NOT NULL,
    user_id text NOT NULL,
    session_id text NOT NULL,
    thread_id text NOT NULL,
    thread_scope integer NOT NULL,
    quota_date date NOT NULL,
    charged boolean NOT NULL,
    remaining integer NOT NULL,
    state text NOT NULL,
    claim_token text NOT NULL,
    claim_expires_at timestamp with time zone NOT NULL,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    updated_at timestamp with time zone DEFAULT now() NOT NULL,
    terminal_reason text DEFAULT ''::text NOT NULL,
    terminal_at timestamp with time zone,
    CONSTRAINT draw_operations_check CHECK (((state = ANY (ARRAY['reserved'::text, 'provider_started'::text])) = (terminal_at IS NULL))),
    CONSTRAINT draw_operations_claim_token_check CHECK ((claim_token <> ''::text)),
    CONSTRAINT draw_operations_message_id_check CHECK ((message_id <> ''::text)),
    CONSTRAINT draw_operations_room_id_check CHECK ((room_id <> ''::text)),
    CONSTRAINT draw_operations_state_check CHECK ((state = ANY (ARRAY['reserved'::text, 'provider_started'::text, 'handoff_completed'::text, 'failed'::text, 'outcome_unknown'::text, 'released'::text]))),
    CONSTRAINT draw_operations_user_id_check CHECK ((user_id <> ''::text))
);

CREATE TABLE public.image_quota_usage (
    user_id text NOT NULL,
    used_date date NOT NULL,
    usage_count integer DEFAULT 0 NOT NULL
)
WITH (autovacuum_vacuum_scale_factor='0.05', autovacuum_vacuum_threshold='50', autovacuum_analyze_scale_factor='0.05', autovacuum_analyze_threshold='50');

CREATE TABLE public.iris_webhook_inbox (
    id bigint NOT NULL,
    scope text NOT NULL,
    message_id text NOT NULL,
    ordering_key text NOT NULL,
    payload jsonb NOT NULL,
    status text DEFAULT 'pending'::text NOT NULL,
    attempts integer DEFAULT 0 NOT NULL,
    available_at timestamp with time zone DEFAULT now() NOT NULL,
    claim_token text,
    lease_until timestamp with time zone,
    terminal_at timestamp with time zone,
    terminal_reason text,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    updated_at timestamp with time zone DEFAULT now() NOT NULL,
    CONSTRAINT chatbot_inbox_scope CHECK ((scope = 'chatbotgo'::text)),
    CONSTRAINT chatbot_inbox_terminal_payload CHECK (((status <> ALL (ARRAY['completed'::text, 'manual_review'::text])) OR (payload = '{}'::jsonb))),
    CONSTRAINT chk_iris_webhook_inbox_attempts CHECK ((attempts >= 0)),
    CONSTRAINT chk_iris_webhook_inbox_lease CHECK ((((status = 'pending'::text) AND (claim_token IS NULL) AND (lease_until IS NULL) AND (terminal_at IS NULL)) OR ((status = 'processing'::text) AND (claim_token IS NOT NULL) AND (lease_until IS NOT NULL) AND (terminal_at IS NULL)) OR ((status = ANY (ARRAY['completed'::text, 'manual_review'::text])) AND (claim_token IS NULL) AND (lease_until IS NULL) AND (terminal_at IS NOT NULL)))),
    CONSTRAINT chk_iris_webhook_inbox_message_id CHECK ((length(btrim(message_id)) > 0)),
    CONSTRAINT chk_iris_webhook_inbox_ordering_key CHECK ((length(btrim(ordering_key)) > 0)),
    CONSTRAINT chk_iris_webhook_inbox_payload CHECK ((jsonb_typeof(payload) = 'object'::text)),
    CONSTRAINT chk_iris_webhook_inbox_status CHECK ((status = ANY (ARRAY['pending'::text, 'processing'::text, 'completed'::text, 'manual_review'::text]))),
    CONSTRAINT chk_iris_webhook_inbox_terminal_reason CHECK ((((status = 'manual_review'::text) AND (length(btrim(COALESCE(terminal_reason, ''::text))) > 0)) OR ((status = 'completed'::text) AND ((terminal_reason IS NULL) OR (length(btrim(terminal_reason)) > 0))) OR ((status <> ALL (ARRAY['manual_review'::text, 'completed'::text])) AND (terminal_reason IS NULL))))
);

CREATE SEQUENCE public.iris_webhook_inbox_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

ALTER SEQUENCE public.iris_webhook_inbox_id_seq OWNED BY public.iris_webhook_inbox.id;

CREATE TABLE public.mention_digest_claims (
    id text NOT NULL,
    room_id text NOT NULL,
    target_user_id text NOT NULL,
    return_message_id text NOT NULL,
    reply_thread_id text NOT NULL,
    reply_thread_scope integer DEFAULT 2 NOT NULL,
    returned_at timestamp with time zone NOT NULL,
    state text DEFAULT 'preparing'::text NOT NULL,
    markdown_body text,
    body_sha256 text,
    remaining_count integer DEFAULT 0 NOT NULL,
    attempts integer DEFAULT 0 NOT NULL,
    last_attempt_at timestamp with time zone,
    completed_at timestamp with time zone,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    updated_at timestamp with time zone DEFAULT now() NOT NULL,
    first_attempt_at timestamp with time zone,
    rich_text boolean DEFAULT false NOT NULL,
    CONSTRAINT mention_digest_claims_attempts_nonnegative CHECK ((attempts >= 0)),
    CONSTRAINT mention_digest_claims_body_hash_valid CHECK (((body_sha256 IS NULL) OR (body_sha256 ~ '^[0-9a-f]{64}$'::text))),
    CONSTRAINT mention_digest_claims_body_size CHECK (((markdown_body IS NULL) OR (char_length(markdown_body) <= 15000))),
    CONSTRAINT mention_digest_claims_id_sha256 CHECK ((id ~ '^[0-9a-f]{64}$'::text)),
    CONSTRAINT mention_digest_claims_remaining_count_nonnegative CHECK ((remaining_count >= 0)),
    CONSTRAINT mention_digest_claims_reply_thread_id_numeric CHECK ((reply_thread_id ~ '^[1-9][0-9]*$'::text)),
    CONSTRAINT mention_digest_claims_reply_thread_scope_valid CHECK ((reply_thread_scope = 2)),
    CONSTRAINT mention_digest_claims_return_message_id_numeric CHECK ((return_message_id ~ '^[1-9][0-9]*$'::text)),
    CONSTRAINT mention_digest_claims_room_id_numeric CHECK ((room_id ~ '^[1-9][0-9]*$'::text)),
    CONSTRAINT mention_digest_claims_state_consistent CHECK ((((state = 'preparing'::text) AND (markdown_body IS NULL) AND (body_sha256 IS NULL) AND (completed_at IS NULL)) OR ((state = 'ready'::text) AND (markdown_body IS NOT NULL) AND (body_sha256 IS NOT NULL) AND (completed_at IS NULL)) OR ((state = 'delivered'::text) AND (markdown_body IS NOT NULL) AND (body_sha256 IS NOT NULL) AND (completed_at IS NOT NULL)) OR ((state = 'failed'::text) AND (completed_at IS NOT NULL) AND (((markdown_body IS NULL) AND (body_sha256 IS NULL)) OR ((markdown_body IS NOT NULL) AND (body_sha256 IS NOT NULL)))))),
    CONSTRAINT mention_digest_claims_state_valid CHECK ((state = ANY (ARRAY['preparing'::text, 'ready'::text, 'delivered'::text, 'failed'::text]))),
    CONSTRAINT mention_digest_claims_target_user_id_not_blank CHECK ((btrim(target_user_id) <> ''::text))
);

CREATE TABLE public.mention_inbox_items (
    id bigint NOT NULL,
    room_id text NOT NULL,
    target_user_id text NOT NULL,
    source_message_id text NOT NULL,
    sender_user_id text NOT NULL,
    sender_name_snapshot text DEFAULT ''::text NOT NULL,
    mentioned_at timestamp with time zone NOT NULL,
    state text DEFAULT 'pending'::text NOT NULL,
    claim_id text,
    resolution_reason text DEFAULT ''::text NOT NULL,
    consumed_at timestamp with time zone,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    updated_at timestamp with time zone DEFAULT now() NOT NULL,
    source_thread_scope integer NOT NULL,
    source_thread_id text,
    CONSTRAINT mention_inbox_items_resolution_reason_valid CHECK ((resolution_reason = ANY (ARRAY[''::text, 'recent_return'::text, 'expired'::text, 'delivered'::text, 'permanent_failure'::text]))),
    CONSTRAINT mention_inbox_items_room_id_numeric CHECK ((room_id ~ '^[1-9][0-9]*$'::text)),
    CONSTRAINT mention_inbox_items_sender_name_snapshot_size CHECK ((char_length(sender_name_snapshot) <= 80)),
    CONSTRAINT mention_inbox_items_sender_user_id_not_blank CHECK ((btrim(sender_user_id) <> ''::text)),
    CONSTRAINT mention_inbox_items_source_message_id_numeric CHECK ((source_message_id ~ '^[1-9][0-9]*$'::text)),
    CONSTRAINT mention_inbox_items_source_thread_context_valid CHECK (((((source_thread_scope = 0) OR (source_thread_scope = 1)) AND (source_thread_id IS NULL)) OR ((source_thread_scope >= 2) AND (source_thread_id ~ '^[1-9][0-9]*$'::text)))),
    CONSTRAINT mention_inbox_items_source_thread_scope_valid CHECK ((source_thread_scope >= 0)),
    CONSTRAINT mention_inbox_items_state_consistent CHECK ((((state = 'pending'::text) AND (claim_id IS NULL) AND (consumed_at IS NULL) AND (resolution_reason = ''::text)) OR ((state = 'claimed'::text) AND (claim_id IS NOT NULL) AND (consumed_at IS NULL) AND (resolution_reason = ''::text)) OR ((state = 'delivered'::text) AND (claim_id IS NOT NULL) AND (consumed_at IS NOT NULL) AND (resolution_reason = 'delivered'::text)) OR ((state = 'ignored'::text) AND (claim_id IS NULL) AND (consumed_at IS NOT NULL) AND (resolution_reason = ANY (ARRAY['recent_return'::text, 'expired'::text, 'permanent_failure'::text]))))),
    CONSTRAINT mention_inbox_items_state_valid CHECK ((state = ANY (ARRAY['pending'::text, 'claimed'::text, 'delivered'::text, 'ignored'::text]))),
    CONSTRAINT mention_inbox_items_target_user_id_not_blank CHECK ((btrim(target_user_id) <> ''::text))
);

CREATE SEQUENCE public.mention_inbox_items_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

ALTER SEQUENCE public.mention_inbox_items_id_seq OWNED BY public.mention_inbox_items.id;

CREATE TABLE public.nickname_projection_events (
    room_id text NOT NULL,
    source_log_id bigint NOT NULL,
    user_id text NOT NULL,
    previous_display_name text DEFAULT ''::text NOT NULL,
    current_display_name text DEFAULT ''::text NOT NULL,
    created_at_ms bigint DEFAULT 0 NOT NULL
)
WITH (autovacuum_vacuum_scale_factor='0.05', autovacuum_vacuum_threshold='100', autovacuum_analyze_scale_factor='0.05', autovacuum_analyze_threshold='100');

CREATE TABLE public.nickname_projection_negative_queries (
    room_id text NOT NULL,
    query text NOT NULL,
    observed_head bigint DEFAULT 0 NOT NULL,
    expires_at timestamp with time zone NOT NULL
)
WITH (autovacuum_vacuum_scale_factor='0.05', autovacuum_vacuum_threshold='50', autovacuum_analyze_scale_factor='0.05', autovacuum_analyze_threshold='50');

CREATE TABLE public.nickname_projection_sync_state (
    room_id text NOT NULL,
    as_of_source_log_id bigint DEFAULT 0 NOT NULL,
    iris_head_source_log_id bigint DEFAULT 0 NOT NULL,
    complete boolean DEFAULT false NOT NULL,
    built_at timestamp with time zone DEFAULT now() NOT NULL,
    expires_at timestamp with time zone DEFAULT now() NOT NULL,
    status text DEFAULT ''::text NOT NULL,
    last_error text DEFAULT ''::text NOT NULL
);

CREATE TABLE public.question_reply_outbox (
    canonical_message_id text NOT NULL,
    user_id text NOT NULL,
    room_id text NOT NULL,
    thread_id text NOT NULL,
    thread_scope integer NOT NULL,
    client_request_id text NOT NULL,
    active_session_id text DEFAULT ''::text NOT NULL,
    session_thread_id text DEFAULT ''::text NOT NULL,
    reply_text text NOT NULL,
    storage_text text NOT NULL,
    input_tokens bigint NOT NULL,
    output_tokens bigint NOT NULL,
    total_tokens bigint NOT NULL,
    cached_input_tokens bigint NOT NULL,
    reasoning_output_tokens bigint NOT NULL,
    model text NOT NULL,
    state text DEFAULT 'staged'::text NOT NULL,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    delivered_at timestamp with time zone,
    terminal_at timestamp with time zone,
    artifact_format text DEFAULT ''::text NOT NULL,
    artifact_file_name text DEFAULT ''::text NOT NULL,
    artifact_content_type text DEFAULT ''::text NOT NULL,
    artifact_content bytea DEFAULT '\x'::bytea NOT NULL,
    reply_kind text DEFAULT 'answer'::text NOT NULL,
    rich_text boolean DEFAULT false NOT NULL,
    CONSTRAINT question_reply_outbox_artifact_consistent CHECK ((((artifact_format = ''::text) AND (artifact_file_name = ''::text) AND (artifact_content_type = ''::text) AND (octet_length(artifact_content) = 0)) OR ((artifact_format = ANY (ARRAY['html'::text, 'txt'::text, 'csv'::text, 'code'::text])) AND (btrim(artifact_file_name) <> ''::text) AND (btrim(artifact_content_type) <> ''::text) AND ((octet_length(artifact_content) >= 1) AND (octet_length(artifact_content) <= 262144))))),
    CONSTRAINT question_reply_outbox_client_request_id_not_blank CHECK ((btrim(client_request_id) <> ''::text)),
    CONSTRAINT question_reply_outbox_delivery_time_consistent CHECK ((((state = ANY (ARRAY['staged'::text, 'blocked'::text, 'canceled'::text])) AND (delivered_at IS NULL)) OR ((state = ANY (ARRAY['delivered'::text, 'finalized'::text])) AND (delivered_at IS NOT NULL)))),
    CONSTRAINT question_reply_outbox_kind_valid CHECK ((reply_kind = ANY (ARRAY['answer'::text, 'notice'::text]))),
    CONSTRAINT question_reply_outbox_message_id_not_blank CHECK ((btrim(canonical_message_id) <> ''::text)),
    CONSTRAINT question_reply_outbox_notice_no_effects CHECK (((reply_kind <> 'notice'::text) OR ((storage_text = ''::text) AND (artifact_format = ''::text) AND (artifact_file_name = ''::text) AND (artifact_content_type = ''::text) AND (octet_length(artifact_content) = 0) AND (input_tokens = 0) AND (output_tokens = 0) AND (total_tokens = 0) AND (cached_input_tokens = 0) AND (reasoning_output_tokens = 0) AND (model = ''::text) AND (active_session_id = ''::text) AND (session_thread_id = ''::text)))),
    CONSTRAINT question_reply_outbox_reply_not_blank CHECK ((btrim(reply_text) <> ''::text)),
    CONSTRAINT question_reply_outbox_room_id_not_blank CHECK ((btrim(room_id) <> ''::text)),
    CONSTRAINT question_reply_outbox_state_valid CHECK ((state = ANY (ARRAY['staged'::text, 'delivered'::text, 'blocked'::text, 'finalized'::text, 'canceled'::text]))),
    CONSTRAINT question_reply_outbox_terminal_time_consistent CHECK ((((state = ANY (ARRAY['staged'::text, 'delivered'::text])) AND (terminal_at IS NULL)) OR ((state = ANY (ARRAY['blocked'::text, 'finalized'::text, 'canceled'::text])) AND (terminal_at IS NOT NULL)))),
    CONSTRAINT question_reply_outbox_thread_scope_nonnegative CHECK ((thread_scope >= 0)),
    CONSTRAINT question_reply_outbox_tokens_nonnegative CHECK (((input_tokens >= 0) AND (output_tokens >= 0) AND (total_tokens >= 0) AND (cached_input_tokens >= 0) AND (reasoning_output_tokens >= 0))),
    CONSTRAINT question_reply_outbox_user_id_not_blank CHECK ((btrim(user_id) <> ''::text))
);

CREATE TABLE public.schema_migrations (
    filename text NOT NULL,
    applied_at timestamp with time zone DEFAULT now() NOT NULL
);

CREATE TABLE public.session_deletion_tombstones (
    session_id text NOT NULL,
    state text DEFAULT 'deleting'::text NOT NULL,
    deleted_at timestamp with time zone DEFAULT now() NOT NULL,
    CONSTRAINT session_deletion_tombstones_session_id_not_blank CHECK ((btrim(session_id) <> ''::text)),
    CONSTRAINT session_deletion_tombstones_state_valid CHECK ((state = ANY (ARRAY['deleting'::text, 'deleted'::text])))
);

CREATE TABLE public.session_metadata (
    session_id text NOT NULL,
    room_id text NOT NULL,
    user_id text NOT NULL,
    thread_id text DEFAULT ''::text NOT NULL,
    seq integer NOT NULL,
    preview text,
    turn_count integer DEFAULT 0 NOT NULL,
    pinned boolean DEFAULT false NOT NULL,
    model text DEFAULT ''::text NOT NULL,
    temperature double precision,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    updated_at timestamp with time zone DEFAULT now() NOT NULL
)
WITH (autovacuum_vacuum_scale_factor='0.05', autovacuum_vacuum_threshold='50', autovacuum_analyze_scale_factor='0.05', autovacuum_analyze_threshold='50');

CREATE TABLE public.session_sequence_counters (
    room_id text NOT NULL,
    user_id text NOT NULL,
    next_seq integer NOT NULL
)
WITH (autovacuum_vacuum_scale_factor='0.05', autovacuum_vacuum_threshold='50', autovacuum_analyze_scale_factor='0.05', autovacuum_analyze_threshold='50');

CREATE TABLE public.session_thread_bindings (
    room_id text NOT NULL,
    user_id text NOT NULL,
    thread_id text NOT NULL,
    session_id text NOT NULL,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    binding_kind text DEFAULT 'implicit_reply'::text NOT NULL,
    CONSTRAINT session_thread_bindings_kind_valid CHECK ((binding_kind = ANY (ARRAY['implicit_reply'::text, 'explicit_load'::text]))),
    CONSTRAINT session_thread_bindings_room_not_blank CHECK ((btrim(room_id) <> ''::text)),
    CONSTRAINT session_thread_bindings_session_not_blank CHECK ((btrim(session_id) <> ''::text)),
    CONSTRAINT session_thread_bindings_thread_not_blank CHECK ((btrim(thread_id) <> ''::text)),
    CONSTRAINT session_thread_bindings_user_not_blank CHECK ((btrim(user_id) <> ''::text))
);

CREATE TABLE public.session_turn_applications (
    session_id text NOT NULL,
    canonical_message_id text NOT NULL,
    applied_at timestamp with time zone DEFAULT now() NOT NULL,
    CONSTRAINT session_turn_applications_message_id_not_blank CHECK ((btrim(canonical_message_id) <> ''::text)),
    CONSTRAINT session_turn_applications_session_id_not_blank CHECK ((btrim(session_id) <> ''::text))
);

CREATE TABLE public.user_preferences (
    user_id text NOT NULL,
    created_at timestamp with time zone DEFAULT now() NOT NULL,
    updated_at timestamp with time zone DEFAULT now() NOT NULL,
    thread_replies_enabled boolean DEFAULT true NOT NULL,
    persona_id text DEFAULT ''::text NOT NULL
);

ALTER TABLE ONLY public.iris_webhook_inbox ALTER COLUMN id SET DEFAULT nextval('public.iris_webhook_inbox_id_seq'::regclass);

ALTER TABLE ONLY public.mention_inbox_items ALTER COLUMN id SET DEFAULT nextval('public.mention_inbox_items_id_seq'::regclass);

ALTER TABLE ONLY public.admin_ai_observations
    ADD CONSTRAINT admin_ai_observations_pkey PRIMARY KEY (id);

ALTER TABLE ONLY public.ai_usage_ledger
    ADD CONSTRAINT ai_usage_ledger_pkey PRIMARY KEY (canonical_message_id);

ALTER TABLE ONLY public.chat_summary_cursors
    ADD CONSTRAINT chat_summary_cursors_pkey PRIMARY KEY (room_id, user_id, thread_id);

ALTER TABLE ONLY public.chatbot_webhook_inbox_metadata
    ADD CONSTRAINT chatbot_webhook_inbox_metadata_pkey PRIMARY KEY (inbox_id);

ALTER TABLE ONLY public.draw_operations
    ADD CONSTRAINT draw_operations_pkey PRIMARY KEY (message_id);

ALTER TABLE ONLY public.image_quota_usage
    ADD CONSTRAINT image_quota_usage_pkey PRIMARY KEY (user_id, used_date);

ALTER TABLE ONLY public.iris_webhook_inbox
    ADD CONSTRAINT iris_webhook_inbox_pkey PRIMARY KEY (id);

ALTER TABLE ONLY public.mention_digest_claims
    ADD CONSTRAINT mention_digest_claims_pkey PRIMARY KEY (id);

ALTER TABLE ONLY public.mention_digest_claims
    ADD CONSTRAINT mention_digest_claims_return_unique UNIQUE (room_id, target_user_id, return_message_id);

ALTER TABLE ONLY public.mention_inbox_items
    ADD CONSTRAINT mention_inbox_items_pkey PRIMARY KEY (id);

ALTER TABLE ONLY public.mention_inbox_items
    ADD CONSTRAINT mention_inbox_items_source_unique UNIQUE (room_id, target_user_id, source_message_id);

ALTER TABLE ONLY public.nickname_projection_events
    ADD CONSTRAINT nickname_projection_events_pkey PRIMARY KEY (room_id, user_id, source_log_id);

ALTER TABLE ONLY public.nickname_projection_negative_queries
    ADD CONSTRAINT nickname_projection_negative_queries_pkey PRIMARY KEY (room_id, query);

ALTER TABLE ONLY public.nickname_projection_sync_state
    ADD CONSTRAINT nickname_projection_sync_state_pkey PRIMARY KEY (room_id);

ALTER TABLE ONLY public.question_reply_outbox
    ADD CONSTRAINT question_reply_outbox_pkey PRIMARY KEY (canonical_message_id);

ALTER TABLE ONLY public.schema_migrations
    ADD CONSTRAINT schema_migrations_pkey PRIMARY KEY (filename);

ALTER TABLE ONLY public.session_deletion_tombstones
    ADD CONSTRAINT session_deletion_tombstones_pkey PRIMARY KEY (session_id);

ALTER TABLE ONLY public.session_metadata
    ADD CONSTRAINT session_metadata_owner_session_key UNIQUE (room_id, user_id, session_id);

ALTER TABLE ONLY public.session_metadata
    ADD CONSTRAINT session_metadata_pkey PRIMARY KEY (session_id);

ALTER TABLE ONLY public.session_metadata
    ADD CONSTRAINT session_metadata_room_id_user_id_seq_key UNIQUE (room_id, user_id, seq);

ALTER TABLE ONLY public.session_sequence_counters
    ADD CONSTRAINT session_sequence_counters_pkey PRIMARY KEY (room_id, user_id);

ALTER TABLE ONLY public.session_thread_bindings
    ADD CONSTRAINT session_thread_bindings_pkey PRIMARY KEY (room_id, user_id, thread_id);

ALTER TABLE ONLY public.session_turn_applications
    ADD CONSTRAINT session_turn_applications_pkey PRIMARY KEY (canonical_message_id);

ALTER TABLE ONLY public.iris_webhook_inbox
    ADD CONSTRAINT uq_iris_webhook_inbox_identity UNIQUE (scope, message_id);

ALTER TABLE ONLY public.user_preferences
    ADD CONSTRAINT user_preferences_pkey PRIMARY KEY (user_id);

CREATE INDEX draw_operations_expired ON public.draw_operations USING btree (claim_expires_at) WHERE (state = ANY (ARRAY['reserved'::text, 'provider_started'::text]));

CREATE INDEX draw_operations_terminal ON public.draw_operations USING btree (terminal_at) WHERE (state = ANY (ARRAY['handoff_completed'::text, 'failed'::text, 'released'::text]));

CREATE INDEX draw_operations_unresolved_quota ON public.draw_operations USING btree (user_id, quota_date) WHERE (charged AND (state = ANY (ARRAY['reserved'::text, 'provider_started'::text, 'outcome_unknown'::text])));

CREATE INDEX idx_admin_ai_observations_started ON public.admin_ai_observations USING btree (started_at);

CREATE INDEX idx_ai_usage_ledger_retention ON public.ai_usage_ledger USING btree (used_date, canonical_message_id);

CREATE INDEX idx_ai_usage_ledger_user_date ON public.ai_usage_ledger USING btree (user_id, used_date) INCLUDE (token_count);

CREATE INDEX idx_chatbot_inbox_backlog ON public.iris_webhook_inbox USING btree (scope, status, created_at) INCLUDE (terminal_at, attempts, id) WHERE (status = ANY (ARRAY['pending'::text, 'processing'::text, 'manual_review'::text]));

CREATE INDEX idx_chatbot_inbox_retry ON public.chatbot_webhook_inbox_metadata USING btree (inbox_id) WHERE retry_scheduled;

CREATE INDEX idx_iris_webhook_inbox_claim ON public.iris_webhook_inbox USING btree (scope, available_at, created_at, id) WHERE (status = ANY (ARRAY['pending'::text, 'processing'::text]));

CREATE INDEX idx_iris_webhook_inbox_head ON public.iris_webhook_inbox USING btree (scope, ordering_key, created_at, id) WHERE (status = ANY (ARRAY['pending'::text, 'processing'::text]));

CREATE INDEX idx_iris_webhook_inbox_head_by_id ON public.iris_webhook_inbox USING btree (scope, ordering_key, id) WHERE (status = ANY (ARRAY['pending'::text, 'processing'::text]));

CREATE INDEX idx_iris_webhook_inbox_lease ON public.iris_webhook_inbox USING btree (scope, lease_until, id) WHERE (status = 'processing'::text);

CREATE INDEX idx_iris_webhook_inbox_pending_age ON public.iris_webhook_inbox USING btree (scope, created_at, id) WHERE (status = 'pending'::text);

CREATE INDEX idx_iris_webhook_inbox_prune ON public.iris_webhook_inbox USING btree (scope, terminal_at, id) WHERE (status = 'completed'::text);

CREATE INDEX idx_iris_webhook_inbox_prune_manual_review ON public.iris_webhook_inbox USING btree (scope, terminal_at, id) WHERE (status = 'manual_review'::text);

CREATE INDEX idx_mention_digest_claims_completed ON public.mention_digest_claims USING btree (completed_at, id) WHERE (completed_at IS NOT NULL);

CREATE UNIQUE INDEX idx_mention_digest_claims_one_active ON public.mention_digest_claims USING btree (room_id, target_user_id) WHERE (state = ANY (ARRAY['preparing'::text, 'ready'::text]));

CREATE INDEX idx_mention_inbox_items_claim ON public.mention_inbox_items USING btree (claim_id, mentioned_at, id) WHERE (claim_id IS NOT NULL);

CREATE INDEX idx_mention_inbox_items_consumed ON public.mention_inbox_items USING btree (consumed_at, id) WHERE (consumed_at IS NOT NULL);

CREATE INDEX idx_mention_inbox_items_pending ON public.mention_inbox_items USING btree (room_id, target_user_id, mentioned_at, id) WHERE (state = 'pending'::text);

CREATE INDEX idx_nickname_projection_current ON public.nickname_projection_events USING btree (room_id, current_display_name, source_log_id DESC);

CREATE INDEX idx_nickname_projection_previous ON public.nickname_projection_events USING btree (room_id, previous_display_name, source_log_id DESC);

CREATE INDEX idx_nickname_projection_user_history ON public.nickname_projection_events USING btree (room_id, user_id, created_at_ms DESC, source_log_id DESC);

CREATE INDEX idx_question_reply_outbox_active_retention ON public.question_reply_outbox USING btree (created_at, canonical_message_id) WHERE (state = ANY (ARRAY['staged'::text, 'delivered'::text]));

CREATE INDEX idx_question_reply_outbox_terminal_retention ON public.question_reply_outbox USING btree (terminal_at, canonical_message_id) WHERE (terminal_at IS NOT NULL);

CREATE INDEX idx_session_deletion_tombstones_retention ON public.session_deletion_tombstones USING btree (deleted_at, session_id);

CREATE INDEX idx_session_meta_pinned ON public.session_metadata USING btree (room_id, user_id) WHERE (pinned = true);

CREATE INDEX idx_session_meta_thread ON public.session_metadata USING btree (room_id, user_id, thread_id);

CREATE INDEX idx_session_meta_user ON public.session_metadata USING btree (room_id, user_id, updated_at DESC);

CREATE INDEX idx_session_turn_applications_retention ON public.session_turn_applications USING btree (applied_at, canonical_message_id);

CREATE INDEX idx_session_turn_applications_session_id ON public.session_turn_applications USING btree (session_id);

CREATE TRIGGER chatbot_inbox_resolution_guard BEFORE INSERT OR UPDATE ON public.chatbot_webhook_inbox_metadata FOR EACH ROW EXECUTE FUNCTION public.check_chatbot_inbox_resolution();

CREATE TRIGGER chatbot_inbox_resolved_state_guard BEFORE UPDATE OF status ON public.iris_webhook_inbox FOR EACH ROW WHEN (((old.status = 'manual_review'::text) AND (new.status IS DISTINCT FROM 'manual_review'::text))) EXECUTE FUNCTION public.check_chatbot_inbox_resolved_state();

CREATE TRIGGER question_reply_outbox_thread_binding AFTER INSERT ON public.question_reply_outbox FOR EACH ROW EXECUTE FUNCTION public.bind_question_reply_thread();

CREATE TRIGGER session_metadata_thread_guard BEFORE INSERT OR UPDATE OF thread_id ON public.session_metadata FOR EACH ROW EXECUTE FUNCTION public.guard_session_metadata_thread();

CREATE TRIGGER trg_mention_digest_first_attempt_at BEFORE INSERT OR UPDATE ON public.mention_digest_claims FOR EACH ROW EXECUTE FUNCTION public.set_mention_digest_first_attempt_at();

ALTER TABLE ONLY public.chatbot_webhook_inbox_metadata
    ADD CONSTRAINT chatbot_webhook_inbox_metadata_inbox_id_fkey FOREIGN KEY (inbox_id) REFERENCES public.iris_webhook_inbox(id) ON DELETE CASCADE;

ALTER TABLE ONLY public.mention_inbox_items
    ADD CONSTRAINT mention_inbox_items_claim_id_fkey FOREIGN KEY (claim_id) REFERENCES public.mention_digest_claims(id) ON DELETE RESTRICT;

ALTER TABLE ONLY public.session_thread_bindings
    ADD CONSTRAINT session_thread_bindings_owner_fkey FOREIGN KEY (room_id, user_id, session_id) REFERENCES public.session_metadata(room_id, user_id, session_id) ON DELETE CASCADE;

ALTER TABLE ONLY public.session_turn_applications
    ADD CONSTRAINT session_turn_applications_session_id_fkey FOREIGN KEY (session_id) REFERENCES public.session_metadata(session_id) ON DELETE CASCADE;

REVOKE ALL ON FUNCTION public.bind_explicit_session_thread(requested_room_id text, requested_user_id text, requested_thread_id text, requested_session_id text) FROM PUBLIC;

REVOKE ALL ON FUNCTION public.bind_session_thread(requested_room_id text, requested_user_id text, requested_thread_id text, requested_session_id text) FROM PUBLIC;

REVOKE ALL ON FUNCTION public.bind_session_thread_internal(requested_room_id text, requested_user_id text, requested_thread_id text, requested_session_id text, requested_bound_at timestamp with time zone) FROM PUBLIC;

DO $policy$
BEGIN
    EXECUTE format('ALTER DATABASE %I SET idle_in_transaction_session_timeout = %L', current_database(), '5min');
END
$policy$;
