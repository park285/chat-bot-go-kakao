CREATE TABLE public.draw_image_context (
    scope_id bytea PRIMARY KEY CHECK (octet_length(scope_id) = 32),
    owner_id bytea NOT NULL CHECK (octet_length(owner_id) = 32),
    payload bytea NOT NULL CHECK (octet_length(payload) BETWEEN 1 AND 29360128),
    stored_at timestamptz NOT NULL,
    expires_at timestamptz,
    valid_until timestamptz NOT NULL
);

CREATE INDEX draw_image_context_expiry ON public.draw_image_context (least(expires_at, valid_until));

CREATE TABLE public.observed_image_context (
    scope_key bytea NOT NULL,
    scope_id bytea GENERATED ALWAYS AS (sha256(scope_key)) STORED PRIMARY KEY,
    payload bytea NOT NULL,
    indexed_at_ms bigint NOT NULL,
    stored_at timestamptz NOT NULL,
    expires_at timestamptz,
    valid_until timestamptz NOT NULL
);

CREATE INDEX observed_image_context_expiry ON public.observed_image_context (least(expires_at, valid_until));
CREATE INDEX observed_image_context_age ON public.observed_image_context (indexed_at_ms);

REVOKE ALL ON TABLE public.draw_image_context, public.observed_image_context FROM PUBLIC;
DO $grant$
BEGIN
    EXECUTE format('GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE public.draw_image_context, public.observed_image_context TO %I', current_setting('chatbotgo.runtime_role'));
END
$grant$;
