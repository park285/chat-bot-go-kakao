UPDATE ai_usage_ledger
SET token_count = CASE WHEN $3 THEN token_count ELSE $2 END,
    state = 'delivered'
WHERE canonical_message_id = $1
