INSERT INTO user_preferences (user_id, persona_id, created_at, updated_at)
VALUES ($1, $2, now(), now())
ON CONFLICT (user_id) DO UPDATE
SET persona_id = EXCLUDED.persona_id,
    updated_at = now()
