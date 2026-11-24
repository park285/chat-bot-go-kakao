ALTER TABLE public.session_metadata ADD COLUMN pin_expires_at timestamptz;

CREATE TABLE public.session_catalog_index (
    room_id text NOT NULL,
    user_id text NOT NULL,
    session_id text COLLATE "C" NOT NULL,
    score double precision NOT NULL,
    expires_at timestamptz,
    PRIMARY KEY (room_id, user_id, session_id),
    FOREIGN KEY (room_id, user_id, session_id) REFERENCES public.session_metadata (room_id, user_id, session_id) ON DELETE CASCADE
);

CREATE TABLE public.session_catalog_active (
    room_id text NOT NULL,
    user_id text NOT NULL,
    session_id text NOT NULL,
    expires_at timestamptz,
    PRIMARY KEY (room_id, user_id),
    FOREIGN KEY (room_id, user_id, session_id) REFERENCES public.session_metadata (room_id, user_id, session_id) ON DELETE CASCADE
);

CREATE INDEX session_catalog_order ON public.session_catalog_index (room_id, user_id, score DESC, session_id DESC);
CREATE INDEX session_catalog_index_expiry ON public.session_catalog_index (expires_at) WHERE expires_at IS NOT NULL;
CREATE INDEX session_catalog_active_expiry ON public.session_catalog_active (expires_at) WHERE expires_at IS NOT NULL;
CREATE INDEX session_catalog_pin_expiry ON public.session_metadata (pin_expires_at) WHERE pin_expires_at IS NOT NULL;

CREATE FUNCTION public.session_catalog_touch(room text, usr text, sid text, activity double precision, ttl_ms bigint, activate boolean DEFAULT false)
RETURNS boolean LANGUAGE plpgsql SECURITY INVOKER SET search_path = pg_catalog, public, pg_temp AS $$
DECLARE
    observed_at timestamptz;
BEGIN
    IF ttl_ms IS NULL OR ttl_ms <= 0 THEN
        RAISE EXCEPTION 'invalid session catalog expiry';
    END IF;
    PERFORM pg_advisory_xact_lock(hashtextextended('question-reply-session:' || sid, 0));
    IF NOT EXISTS (SELECT FROM public.session_metadata WHERE (room_id, user_id, session_id) = (room, usr, sid))
       OR EXISTS (SELECT FROM public.session_deletion_tombstones WHERE session_id = sid) THEN
        RETURN false;
    END IF;
    PERFORM pg_advisory_xact_lock(hashtextextended(length(room)::text || ':' || room || usr, 57));
    observed_at := clock_timestamp();
    DELETE FROM public.session_catalog_index WHERE (room_id, user_id) = (room, usr) AND expires_at <= observed_at;
    INSERT INTO public.session_catalog_index AS idx (room_id, user_id, session_id, score, expires_at)
    VALUES (room, usr, sid, activity, (SELECT expires_at FROM public.session_catalog_index WHERE (room_id, user_id) = (room, usr) LIMIT 1))
    ON CONFLICT (room_id, user_id, session_id) DO UPDATE SET score = EXCLUDED.score WHERE NOT activate;
    DELETE FROM public.session_catalog_index WHERE (room_id, user_id) = (room, usr) AND session_id IN (
        SELECT session_id FROM public.session_catalog_index WHERE (room_id, user_id) = (room, usr) AND session_id <> sid
        ORDER BY score DESC, session_id DESC OFFSET 199
    );
    IF activate THEN
        INSERT INTO public.session_catalog_active (room_id, user_id, session_id, expires_at)
        VALUES (room, usr, sid, observed_at + ttl_ms * interval '1 millisecond')
        ON CONFLICT (room_id, user_id) DO UPDATE SET session_id = EXCLUDED.session_id, expires_at = EXCLUDED.expires_at;
    ELSE
        UPDATE public.session_catalog_active SET expires_at = observed_at + ttl_ms * interval '1 millisecond'
        WHERE (room_id, user_id, session_id) = (room, usr, sid) AND (expires_at IS NULL OR expires_at > observed_at);
    END IF;
    RETURN true;
END
$$;

REVOKE ALL ON FUNCTION public.session_catalog_touch(text,text,text,double precision,bigint,boolean) FROM PUBLIC;
DO $grant$
BEGIN
    EXECUTE format('GRANT EXECUTE ON FUNCTION public.session_catalog_touch(text,text,text,double precision,bigint,boolean) TO %I', current_setting('chatbotgo.runtime_role'));
    EXECUTE format('GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE public.session_catalog_index, public.session_catalog_active TO %I', current_setting('chatbotgo.runtime_role'));
END
$grant$;
