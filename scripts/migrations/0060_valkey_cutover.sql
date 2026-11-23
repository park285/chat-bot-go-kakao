CREATE TABLE public.iris_nonce (
    scope text NOT NULL,
    nonce_key text NOT NULL CONSTRAINT chk_iris_nonce_digest CHECK (nonce_key ~ '^[0-9a-f]{64}$'),
    expires_at timestamptz NOT NULL,
    created_at timestamptz NOT NULL DEFAULT now(),
    CONSTRAINT pk_iris_nonce PRIMARY KEY (scope, nonce_key)
);
CREATE INDEX idx_iris_nonce_prune ON public.iris_nonce (scope, expires_at);
CREATE TABLE public.chatbot_valkey_cutover (
    singleton boolean PRIMARY KEY CHECK (singleton),
    target_id uuid NOT NULL DEFAULT gen_random_uuid(),
    disposition text NOT NULL CHECK (disposition IN ('pending_fresh','pending_legacy','fresh','imported')),
    source_run_id text CHECK (source_run_id ~ '^[0-9a-f]{40}$'),
    source_fence bytea CHECK (octet_length(source_fence) = 32),
    imported_at timestamptz,
    counts jsonb,
    CHECK ((disposition = 'imported') = (source_run_id IS NOT NULL)),
    CHECK ((disposition = 'imported') = (source_fence IS NOT NULL)),
    CHECK ((disposition IN ('fresh','imported')) = (imported_at IS NOT NULL)),
    CHECK ((disposition IN ('fresh','imported')) = (counts IS NOT NULL)),
    CONSTRAINT chatbot_cutover_counts CHECK (
        (disposition <> 'fresh' OR counts = '{}'::jsonb) AND
        (disposition <> 'imported' OR (jsonb_typeof(counts) = 'object'
            AND counts ?& ARRAY['catalog','context','draw','observed','audit','abuse','nonce']
            AND counts - ARRAY['catalog','context','draw','observed','audit','abuse','nonce'] = '{}'::jsonb
            AND NOT counts @? '$.* ? (@.type() != "number" || @ < 0 || @ != @.floor())')))
);
INSERT INTO public.chatbot_valkey_cutover (singleton, disposition)
SELECT true, CASE WHEN current_setting('chatbotgo.installing_empty_database') = 'true'
                  THEN 'pending_fresh' ELSE 'pending_legacy' END;

CREATE FUNCTION public.chatbot_seal_cutover() RETURNS trigger
LANGUAGE plpgsql SET search_path TO pg_catalog AS $$
BEGIN
    IF TG_OP = 'UPDATE' THEN
        IF OLD.singleton = NEW.singleton AND OLD.target_id = NEW.target_id AND
            ((OLD.disposition = 'pending_fresh' AND NEW.disposition = 'fresh') OR
             (OLD.disposition = 'pending_legacy' AND NEW.disposition = 'imported')) THEN
            RETURN NEW;
        END IF;
    END IF;
    RAISE EXCEPTION 'cutover receipt cannot be replaced or reopened';
END;
$$;
CREATE TRIGGER chatbot_cutover_seal BEFORE INSERT OR UPDATE OR DELETE ON public.chatbot_valkey_cutover
FOR EACH ROW EXECUTE FUNCTION public.chatbot_seal_cutover();
CREATE TRIGGER chatbot_cutover_no_truncate BEFORE TRUNCATE ON public.chatbot_valkey_cutover
FOR EACH STATEMENT EXECUTE FUNCTION public.chatbot_seal_cutover();
REVOKE ALL ON TABLE public.iris_nonce, public.chatbot_valkey_cutover FROM PUBLIC;
DO $$
BEGIN
    EXECUTE format('GRANT SELECT, INSERT, UPDATE, DELETE ON public.iris_nonce TO %I', current_setting('chatbotgo.runtime_role'));
    EXECUTE format('GRANT SELECT, UPDATE ON public.chatbot_valkey_cutover TO %I', current_setting('chatbotgo.runtime_role'));
END;
$$;
