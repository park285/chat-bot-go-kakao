ALTER TABLE mention_inbox_items
    ADD COLUMN IF NOT EXISTS source_thread_scope INTEGER NOT NULL DEFAULT 0,
    ADD COLUMN IF NOT EXISTS source_thread_id TEXT;

ALTER TABLE mention_inbox_items
    ALTER COLUMN source_thread_scope DROP DEFAULT,
    ADD CONSTRAINT mention_inbox_items_source_thread_scope_valid
        CHECK (source_thread_scope >= 0),
    ADD CONSTRAINT mention_inbox_items_source_thread_context_valid CHECK (
        ((source_thread_scope = 0 OR source_thread_scope = 1) AND source_thread_id IS NULL)
        OR (source_thread_scope >= 2 AND source_thread_id ~ '^[1-9][0-9]*$')
    );
