INSERT INTO user_preferences (user_id, chat_model, chat_temperature, created_at, updated_at)
VALUES ($1, $2, $3, now(), now())
ON CONFLICT (user_id) DO UPDATE
SET chat_model = EXCLUDED.chat_model,
    chat_temperature = EXCLUDED.chat_temperature,
    updated_at = now()
