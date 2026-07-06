INSERT INTO user_preferences (user_id, memory_enabled, chat_model, chat_temperature, created_at, updated_at)
VALUES ($1, true, $2, $3, now(), now())
ON CONFLICT (user_id) DO UPDATE SET
    chat_model = $2,
    chat_temperature = $3,
    updated_at = now()
