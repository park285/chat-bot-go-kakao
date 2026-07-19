INSERT INTO ai_usage_ledger (canonical_message_id, user_id, used_date, token_count, state)
VALUES ($1, $2, $3, $4, 'pending')
ON CONFLICT (canonical_message_id) DO UPDATE SET canonical_message_id = EXCLUDED.canonical_message_id
RETURNING token_count, state = 'delivered'
