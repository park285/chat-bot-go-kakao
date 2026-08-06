ALTER TABLE webhook_inbox
    ADD COLUMN IF NOT EXISTS traceparent text;
