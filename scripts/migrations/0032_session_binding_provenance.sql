-- 자동 답변 라우팅으로 생긴 alias와 사용자가 명시적으로 불러온 세션 alias를 구분한다.
-- 기존 행은 모두 implicit_reply로 보존하되 자동 세션 해석에서는 사용하지 않는다.
ALTER TABLE session_thread_bindings
    ADD COLUMN IF NOT EXISTS binding_kind TEXT;

UPDATE session_thread_bindings
SET binding_kind = 'implicit_reply'
WHERE binding_kind IS NULL;

ALTER TABLE session_thread_bindings
    DROP CONSTRAINT IF EXISTS session_thread_bindings_kind_not_null_guard;

ALTER TABLE session_thread_bindings
    ADD CONSTRAINT session_thread_bindings_kind_not_null_guard
        CHECK (binding_kind IS NOT NULL) NOT VALID;

ALTER TABLE session_thread_bindings
    VALIDATE CONSTRAINT session_thread_bindings_kind_not_null_guard;

ALTER TABLE session_thread_bindings
    ALTER COLUMN binding_kind SET DEFAULT 'implicit_reply',
    ALTER COLUMN binding_kind SET NOT NULL;

ALTER TABLE session_thread_bindings
    DROP CONSTRAINT session_thread_bindings_kind_not_null_guard;

ALTER TABLE session_thread_bindings
    DROP CONSTRAINT IF EXISTS session_thread_bindings_kind_valid;

ALTER TABLE session_thread_bindings
    ADD CONSTRAINT session_thread_bindings_kind_valid
        CHECK (binding_kind IN ('implicit_reply', 'explicit_load')) NOT VALID;

ALTER TABLE session_thread_bindings
    VALIDATE CONSTRAINT session_thread_bindings_kind_valid;

-- !세션 불러오기의 명시적 사용자 의도만 durable alias로 승격한다.
-- 기존 implicit row를 같은 owner/session으로 다시 불러오면 새 행 생성과 동일하게
-- true를 반환해 active pointer 실패 시 기존 보상 삭제 경로가 격리 상태를 복원한다.
CREATE OR REPLACE FUNCTION bind_explicit_session_thread(
    requested_room_id TEXT,
    requested_user_id TEXT,
    requested_thread_id TEXT,
    requested_session_id TEXT
) RETURNS BOOLEAN
LANGUAGE plpgsql
AS $function$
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
$function$;

-- exact thread metadata가 새 격리 owner다. 과거 implicit alias는 같은 thread의
-- 새 exact owner 생성을 막지 않으며, 같은 transaction에서 제거되어 재등장하지 않는다.
CREATE OR REPLACE FUNCTION guard_session_metadata_thread()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $function$
DECLARE
    existing_session_id TEXT;
BEGIN
    IF TG_OP = 'UPDATE' THEN
        IF btrim(NEW.thread_id) IS DISTINCT FROM btrim(OLD.thread_id) AND
           btrim(NEW.thread_id) <> '' THEN
            PERFORM bind_session_thread_internal(
                OLD.room_id,
                OLD.user_id,
                NEW.thread_id,
                OLD.session_id,
                false
            );
        END IF;

        NEW.thread_id := OLD.thread_id;
        RETURN NEW;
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
