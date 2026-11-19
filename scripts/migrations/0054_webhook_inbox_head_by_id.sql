CREATE INDEX IF NOT EXISTS idx_iris_webhook_inbox_head_by_id
    ON public.iris_webhook_inbox (scope, ordering_key, id)
    WHERE status IN ('pending', 'processing');
