CREATE INDEX IF NOT EXISTS idx_webhook_inbox_backlog_snapshot
    ON webhook_inbox (status, created_at)
    INCLUDE (completed_at, id)
    WHERE status IN ('pending', 'retry', 'processing', 'dead');
