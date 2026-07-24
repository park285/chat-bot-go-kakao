-- Open-chat reply thread와 managed session 사이의 immutable durable binding.
-- owner당 200은 Valkey session index의 oldest-trim과 같은 의미의 상한이다: binding은
-- 답변된 root 질문마다 1개씩 쌓이므로 cap 도달 시 가장 오래된 binding을 축출하고,
-- 하드 실패(구 PTB03)는 존재하지 않는다.
-- production 적용 이후에는 이 파일을 in-place 수정하지 말 것. 정책·스키마 변경은
-- 후속 migration으로만 하며, 그 순간 "0030 재적용 repair" 계약은 무효가 된다.

DO $migration$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_constraint
        WHERE conrelid = 'session_metadata'::regclass
          AND conname = 'session_metadata_owner_session_key'
    ) THEN
        ALTER TABLE session_metadata
            ADD CONSTRAINT session_metadata_owner_session_key
            UNIQUE (room_id, user_id, session_id);
    END IF;
END
$migration$;

CREATE TABLE IF NOT EXISTS session_thread_bindings (
    room_id    TEXT        NOT NULL,
    user_id    TEXT        NOT NULL,
    thread_id  TEXT        NOT NULL,
    session_id TEXT        NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT session_thread_bindings_pkey
        PRIMARY KEY (room_id, user_id, thread_id),
    CONSTRAINT session_thread_bindings_room_not_blank
        CHECK (btrim(room_id) <> ''),
    CONSTRAINT session_thread_bindings_user_not_blank
        CHECK (btrim(user_id) <> ''),
    CONSTRAINT session_thread_bindings_thread_not_blank
        CHECK (btrim(thread_id) <> ''),
    CONSTRAINT session_thread_bindings_session_not_blank
        CHECK (btrim(session_id) <> ''),
    CONSTRAINT session_thread_bindings_owner_fkey
        FOREIGN KEY (room_id, user_id, session_id)
        REFERENCES session_metadata (room_id, user_id, session_id)
        ON DELETE CASCADE
);

ALTER TABLE session_thread_bindings
    ADD COLUMN IF NOT EXISTS room_id TEXT,
    ADD COLUMN IF NOT EXISTS user_id TEXT,
    ADD COLUMN IF NOT EXISTS thread_id TEXT,
    ADD COLUMN IF NOT EXISTS session_id TEXT,
    ADD COLUMN IF NOT EXISTS created_at TIMESTAMPTZ DEFAULT now();

UPDATE session_thread_bindings
SET created_at = now()
WHERE created_at IS NULL;

ALTER TABLE session_thread_bindings
    DROP CONSTRAINT IF EXISTS session_thread_bindings_room_not_null_guard,
    DROP CONSTRAINT IF EXISTS session_thread_bindings_user_not_null_guard,
    DROP CONSTRAINT IF EXISTS session_thread_bindings_thread_not_null_guard,
    DROP CONSTRAINT IF EXISTS session_thread_bindings_session_not_null_guard,
    DROP CONSTRAINT IF EXISTS session_thread_bindings_created_not_null_guard;

ALTER TABLE session_thread_bindings
    ADD CONSTRAINT session_thread_bindings_room_not_null_guard
        CHECK (room_id IS NOT NULL) NOT VALID,
    ADD CONSTRAINT session_thread_bindings_user_not_null_guard
        CHECK (user_id IS NOT NULL) NOT VALID,
    ADD CONSTRAINT session_thread_bindings_thread_not_null_guard
        CHECK (thread_id IS NOT NULL) NOT VALID,
    ADD CONSTRAINT session_thread_bindings_session_not_null_guard
        CHECK (session_id IS NOT NULL) NOT VALID,
    ADD CONSTRAINT session_thread_bindings_created_not_null_guard
        CHECK (created_at IS NOT NULL) NOT VALID;

ALTER TABLE session_thread_bindings
    VALIDATE CONSTRAINT session_thread_bindings_room_not_null_guard;
ALTER TABLE session_thread_bindings
    VALIDATE CONSTRAINT session_thread_bindings_user_not_null_guard;
ALTER TABLE session_thread_bindings
    VALIDATE CONSTRAINT session_thread_bindings_thread_not_null_guard;
ALTER TABLE session_thread_bindings
    VALIDATE CONSTRAINT session_thread_bindings_session_not_null_guard;
ALTER TABLE session_thread_bindings
    VALIDATE CONSTRAINT session_thread_bindings_created_not_null_guard;

ALTER TABLE session_thread_bindings
    ALTER COLUMN room_id SET NOT NULL,
    ALTER COLUMN user_id SET NOT NULL,
    ALTER COLUMN thread_id SET NOT NULL,
    ALTER COLUMN session_id SET NOT NULL,
    ALTER COLUMN created_at SET NOT NULL,
    ALTER COLUMN created_at SET DEFAULT now();

ALTER TABLE session_thread_bindings
    DROP CONSTRAINT session_thread_bindings_room_not_null_guard,
    DROP CONSTRAINT session_thread_bindings_user_not_null_guard,
    DROP CONSTRAINT session_thread_bindings_thread_not_null_guard,
    DROP CONSTRAINT session_thread_bindings_session_not_null_guard,
    DROP CONSTRAINT session_thread_bindings_created_not_null_guard;

DO $migration$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_constraint
        WHERE conrelid = 'session_thread_bindings'::regclass
          AND contype = 'p'
    ) THEN
        ALTER TABLE session_thread_bindings
            ADD CONSTRAINT session_thread_bindings_pkey
            PRIMARY KEY (room_id, user_id, thread_id);
    END IF;
END
$migration$;

ALTER TABLE session_thread_bindings
    DROP CONSTRAINT IF EXISTS session_thread_bindings_room_not_blank,
    DROP CONSTRAINT IF EXISTS session_thread_bindings_user_not_blank,
    DROP CONSTRAINT IF EXISTS session_thread_bindings_thread_not_blank,
    DROP CONSTRAINT IF EXISTS session_thread_bindings_session_not_blank,
    DROP CONSTRAINT IF EXISTS session_thread_bindings_owner_fkey;

ALTER TABLE session_thread_bindings
    ADD CONSTRAINT session_thread_bindings_room_not_blank
        CHECK (btrim(room_id) <> '') NOT VALID,
    ADD CONSTRAINT session_thread_bindings_user_not_blank
        CHECK (btrim(user_id) <> '') NOT VALID,
    ADD CONSTRAINT session_thread_bindings_thread_not_blank
        CHECK (btrim(thread_id) <> '') NOT VALID,
    ADD CONSTRAINT session_thread_bindings_session_not_blank
        CHECK (btrim(session_id) <> '') NOT VALID,
    ADD CONSTRAINT session_thread_bindings_owner_fkey
        FOREIGN KEY (room_id, user_id, session_id)
        REFERENCES session_metadata (room_id, user_id, session_id)
        ON DELETE CASCADE NOT VALID;

ALTER TABLE session_thread_bindings
    VALIDATE CONSTRAINT session_thread_bindings_room_not_blank;
ALTER TABLE session_thread_bindings
    VALIDATE CONSTRAINT session_thread_bindings_user_not_blank;
ALTER TABLE session_thread_bindings
    VALIDATE CONSTRAINT session_thread_bindings_thread_not_blank;
ALTER TABLE session_thread_bindings
    VALIDATE CONSTRAINT session_thread_bindings_session_not_blank;
ALTER TABLE session_thread_bindings
    VALIDATE CONSTRAINT session_thread_bindings_owner_fkey;

DROP FUNCTION IF EXISTS bind_session_thread_internal(TEXT, TEXT, TEXT, TEXT, BOOLEAN);

CREATE OR REPLACE FUNCTION bind_session_thread_internal(
    requested_room_id TEXT,
    requested_user_id TEXT,
    requested_thread_id TEXT,
    requested_session_id TEXT,
    lock_session BOOLEAN,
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

    -- 일반 경로는 삭제 경로와 같은 session lock을 먼저 잡은 뒤 owner lock을
    -- 기다린다. metadata update trigger는 이미 owner row lock을 보유하므로
    -- owner lock을 기다리면 outbox 경로와 교착할 수 있다. 이 경로는 try-lock으로
    -- 즉시 실패해 row lock을 놓고, 재시도 가능한 lock_not_available을 반환한다.
    IF lock_session THEN
        PERFORM pg_advisory_xact_lock(
            hashtextextended('question-reply-session:' || normalized_session_id, 0)
        );

        PERFORM pg_advisory_xact_lock(
            hashtextextended(
                'session-thread-owner:' || normalized_room_id || chr(31) || normalized_user_id,
                0
            )
        );
    ELSIF NOT pg_try_advisory_xact_lock(
        hashtextextended(
            'session-thread-owner:' || normalized_room_id || chr(31) || normalized_user_id,
            0
        )
    ) THEN
        RAISE EXCEPTION 'session thread binding owner is busy'
            USING ERRCODE = '55P03';
    END IF;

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
        requested_session_id,
        true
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

    SELECT binding.session_id
    INTO existing_session_id
    FROM session_thread_bindings AS binding
    WHERE binding.room_id = btrim(NEW.room_id)
      AND binding.user_id = btrim(NEW.user_id)
      AND binding.thread_id = btrim(NEW.thread_id)
    LIMIT 1;

    IF FOUND AND existing_session_id <> btrim(NEW.session_id) THEN
        RAISE EXCEPTION 'session metadata thread conflicts with an existing binding'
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

DROP TRIGGER IF EXISTS session_metadata_thread_guard ON session_metadata;
CREATE TRIGGER session_metadata_thread_guard
BEFORE INSERT OR UPDATE OF thread_id ON session_metadata
FOR EACH ROW
EXECUTE FUNCTION guard_session_metadata_thread();

CREATE OR REPLACE FUNCTION bind_question_reply_thread()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $function$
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
$function$;

DROP TRIGGER IF EXISTS question_reply_outbox_thread_binding ON question_reply_outbox;
CREATE TRIGGER question_reply_outbox_thread_binding
AFTER INSERT ON question_reply_outbox
FOR EACH ROW
EXECUTE FUNCTION bind_question_reply_thread();

-- retained outbox의 thread별 최초 기록만 binding으로 승격한다. exact metadata 소유
-- thread, 이미 binding이 있는 thread(first-binding-wins — 재적용이 라이브 binding과
-- 충돌하면 안 됨), 삭제 중/삭제된 세션은 제외해 backfill이 PTB01/PTB02로 migration
-- 전체를 abort시킬 수 없게 한다. first_seen 오름차순으로 순회하므로 owner당 200개
-- 초과분은 축출 규칙이 오래된 thread부터 밀어내 최신 200개가 남는다.
DO $backfill$
DECLARE
    retained RECORD;
BEGIN
    FOR retained IN
        SELECT candidate.room_id,
               candidate.user_id,
               candidate.thread_id,
               candidate.active_session_id,
               candidate.first_seen_at
        FROM (
            SELECT DISTINCT ON (outbox.room_id, outbox.user_id, outbox.thread_id)
                   outbox.room_id,
                   outbox.user_id,
                   outbox.thread_id,
                   outbox.active_session_id,
                   outbox.created_at AS first_seen_at
            FROM question_reply_outbox AS outbox
            WHERE btrim(outbox.thread_id) <> ''
              AND btrim(outbox.active_session_id) <> ''
              AND EXISTS (
                  SELECT 1
                  FROM session_metadata AS metadata
                  WHERE metadata.room_id = outbox.room_id
                    AND metadata.user_id = outbox.user_id
                    AND metadata.session_id = outbox.active_session_id
              )
              AND NOT EXISTS (
                  SELECT 1
                  FROM session_metadata AS exact
                  WHERE exact.room_id = outbox.room_id
                    AND exact.user_id = outbox.user_id
                    AND exact.thread_id = outbox.thread_id
              )
              AND NOT EXISTS (
                  SELECT 1
                  FROM session_thread_bindings AS bound
                  WHERE bound.room_id = outbox.room_id
                    AND bound.user_id = outbox.user_id
                    AND bound.thread_id = outbox.thread_id
              )
              AND NOT EXISTS (
                  SELECT 1
                  FROM session_deletion_tombstones AS tombstone
                  WHERE tombstone.session_id = outbox.active_session_id
                    AND tombstone.state IN ('deleting', 'deleted')
              )
            ORDER BY outbox.room_id,
                     outbox.user_id,
                     outbox.thread_id,
                     outbox.created_at,
                     outbox.canonical_message_id
        ) AS candidate
        ORDER BY candidate.room_id,
                 candidate.user_id,
                 candidate.first_seen_at,
                 candidate.thread_id
    LOOP
        PERFORM bind_session_thread_internal(
            retained.room_id,
            retained.user_id,
            retained.thread_id,
            retained.active_session_id,
            true,
            retained.first_seen_at
        );
    END LOOP;
END
$backfill$;
