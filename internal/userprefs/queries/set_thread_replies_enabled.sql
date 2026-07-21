INSERT INTO user_preferences (user_id, thread_replies_enabled, created_at, updated_at)
VALUES ($1, $2, now(), now())
ON CONFLICT (user_id) DO UPDATE
SET thread_replies_enabled = EXCLUDED.thread_replies_enabled,
    updated_at = now()
