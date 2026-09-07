ALTER TABLE webhook_inbox
    ADD COLUMN IF NOT EXISTS resolved_at TIMESTAMPTZ,
    ADD COLUMN IF NOT EXISTS resolved_by TEXT,
    ADD COLUMN IF NOT EXISTS resolution_disposition TEXT;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM pg_constraint
        WHERE conrelid = 'public.webhook_inbox'::regclass
          AND conname = 'webhook_inbox_resolution_consistent'
    ) THEN
        ALTER TABLE webhook_inbox
            ADD CONSTRAINT webhook_inbox_resolution_consistent CHECK (
                (resolved_at IS NULL AND resolved_by IS NULL AND resolution_disposition IS NULL)
                OR (
                    status = 'dead'
                    -- CHECK의 NULL 결과도 통과하므로 각 필드의 존재를 명시한다.
                    AND resolved_at IS NOT NULL
                    AND resolved_by IS NOT NULL
                    AND resolution_disposition IS NOT NULL
                    AND resolved_by = btrim(resolved_by, E' \t\n\r\f\013')
                    AND length(resolved_by) > 0
                    AND length(resolved_by) <= 128
                    AND resolution_disposition = 'closed_without_replay'
                )
            );
    END IF;
END
$$;
