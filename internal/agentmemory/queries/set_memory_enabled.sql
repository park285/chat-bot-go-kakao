INSERT INTO user_preferences (user_id, memory_enabled, created_at, updated_at)
VALUES ($1, $2, now(), now())
ON CONFLICT (user_id) DO UPDATE SET
    memory_enabled = $2,
    updated_at = now()
