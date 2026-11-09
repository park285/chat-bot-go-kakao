-- 0032 이전 binary는 rollback 대상이 아니므로, 그 binary가 session_metadata.thread_id를 UPDATE해
-- implicit alias를 만들던 경로를 퇴역한다. thread_id는 생성 시점의 정본이며 이후 변경은 거절한다.
-- 그 경로만 쓰던 bind_session_thread_internal의 try-lock(55P03) 분기와 lock_session 인자도 지운다.
-- 현재 binary는 thread_id를 UPDATE하지 않는다(upsert_metadata는 preview·turn_count·updated_at만 갱신).
CREATE OR REPLACE FUNCTION bind_session_thread_internal(
    requested_room_id TEXT,
    requested_user_id TEXT,
    requested_thread_id TEXT,
    requested_session_id TEXT,
    requested_bound_at TIMESTAMPTZ DEFAULT now()
) RETURNS BOOLEAN
LANGUAGE plpgsql
AS $function$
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

    -- 삭제 경로와 같은 순서로 session lock을 먼저 잡은 뒤 owner lock을 기다린다.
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
$function$;

CREATE OR REPLACE FUNCTION bind_session_thread(
    requested_room_id TEXT,
    requested_user_id TEXT,
    requested_thread_id TEXT,
    requested_session_id TEXT
) RETURNS BOOLEAN
LANGUAGE SQL
AS $function$
    SELECT bind_session_thread_internal(
        requested_room_id,
        requested_user_id,
        requested_thread_id,
        requested_session_id
    )
$function$;

CREATE OR REPLACE FUNCTION guard_session_metadata_thread()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $function$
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
$function$;

DROP FUNCTION bind_session_thread_internal(TEXT, TEXT, TEXT, TEXT, BOOLEAN, TIMESTAMPTZ);

-- 새로 만든 함수는 PUBLIC EXECUTE를 가지므로 0042와 같이 회수한다.
REVOKE EXECUTE ON FUNCTION public.bind_session_thread_internal(text, text, text, text, timestamptz) FROM PUBLIC;
