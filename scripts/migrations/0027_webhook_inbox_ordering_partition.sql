ALTER TABLE webhook_inbox
    ADD COLUMN IF NOT EXISTS ordering_partition TEXT;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_constraint
        WHERE conrelid = 'public.webhook_inbox'::regclass
          AND conname = 'webhook_inbox_ordering_partition_not_blank'
    ) THEN
        ALTER TABLE webhook_inbox
            ADD CONSTRAINT webhook_inbox_ordering_partition_not_blank
            CHECK (ordering_partition IS NULL OR btrim(ordering_partition) <> '');
    END IF;
END
$$;

CREATE INDEX IF NOT EXISTS idx_webhook_inbox_ordering_partition
    ON webhook_inbox (ordering_key, ordering_partition, id)
    WHERE status IN ('pending', 'processing', 'retry');
