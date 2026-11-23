CREATE TABLE public.session_context_parts (
    session_id text NOT NULL REFERENCES public.session_metadata(session_id) ON DELETE CASCADE,
    part text NOT NULL CHECK (part IN ('recent','recent_meta','state','meta','segments','applied_exchanges')),
    body text NOT NULL DEFAULT '',
    expires_at timestamptz,
    PRIMARY KEY (session_id, part),
    CHECK ((part IN ('state','meta','recent_meta')) = (body <> ''))
);

CREATE INDEX session_context_expiry ON public.session_context_parts (expires_at, session_id, part) WHERE expires_at IS NOT NULL;

CREATE TABLE public.session_context_items (
    session_id text NOT NULL,
    part text NOT NULL CHECK (part IN ('recent','segments','applied_exchanges')),
    item_key text NOT NULL,
    ordinal bigint,
    body text NOT NULL DEFAULT '',
    PRIMARY KEY (session_id, part, item_key),
    FOREIGN KEY (session_id, part) REFERENCES public.session_context_parts ON DELETE CASCADE,
    CHECK ((part = 'applied_exchanges') = (ordinal IS NULL)),
    CHECK ((part = 'applied_exchanges') = (body = ''))
);

CREATE UNIQUE INDEX session_context_item_order ON public.session_context_items (session_id, part, ordinal) WHERE ordinal IS NOT NULL;

DO $grant$
BEGIN
    EXECUTE format('GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE public.session_context_items, public.session_context_parts TO %I', current_setting('chatbotgo.runtime_role'));
END
$grant$;
