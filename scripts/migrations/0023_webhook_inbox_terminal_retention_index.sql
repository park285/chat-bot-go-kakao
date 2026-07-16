CREATE INDEX IF NOT EXISTS idx_webhook_inbox_terminal_retention
    ON webhook_inbox (completed_at, id)
    WHERE status IN ('succeeded', 'dead', 'stale')
      AND completed_at IS NOT NULL;
