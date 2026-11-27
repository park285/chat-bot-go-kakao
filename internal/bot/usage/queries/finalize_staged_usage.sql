UPDATE ai_usage_ledger
SET state = 'delivered'
WHERE canonical_message_id = ?1
