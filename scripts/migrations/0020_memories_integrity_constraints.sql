DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_constraint
        WHERE conname = 'memories_id_not_blank'
          AND conrelid = 'public.memories'::regclass
    ) THEN
        ALTER TABLE memories
            ADD CONSTRAINT memories_id_not_blank
            CHECK (id !~ '^[[:space:]]*$') NOT VALID;
    END IF;
END $$;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_constraint
        WHERE conname = 'memories_room_not_blank'
          AND conrelid = 'public.memories'::regclass
    ) THEN
        ALTER TABLE memories
            ADD CONSTRAINT memories_room_not_blank
            CHECK (room_id !~ '^[[:space:]]*$') NOT VALID;
    END IF;
END $$;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_constraint
        WHERE conname = 'memories_owner_scope_consistent'
          AND conrelid = 'public.memories'::regclass
    ) THEN
        ALTER TABLE memories
            ADD CONSTRAINT memories_owner_scope_consistent
            CHECK (
                (
                    user_id !~ '^[[:space:]]*$'
                    AND scope_key = 'user::' || regexp_replace(
                        user_id,
                        '(^[[:space:]]+|[[:space:]]+$)',
                        '',
                        'g'
                    )
                )
                OR
                (
                    user_id ~ '^[[:space:]]*$'
                    AND scope_key = 'room::' || regexp_replace(
                        room_id,
                        '(^[[:space:]]+|[[:space:]]+$)',
                        '',
                        'g'
                    )
                )
            ) NOT VALID;
    END IF;
END $$;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_constraint
        WHERE conname = 'memories_tags_json_array'
          AND conrelid = 'public.memories'::regclass
    ) THEN
        ALTER TABLE memories
            ADD CONSTRAINT memories_tags_json_array
            CHECK (jsonb_typeof(tags) = 'array') NOT VALID;
    END IF;
END $$;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_constraint
        WHERE conname = 'memories_importance_range'
          AND conrelid = 'public.memories'::regclass
    ) THEN
        ALTER TABLE memories
            ADD CONSTRAINT memories_importance_range
            CHECK (importance >= 0 AND importance <= 1) NOT VALID;
    END IF;
END $$;
