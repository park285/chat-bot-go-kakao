SELECT COALESCE(SUM(token_count), 0)::BIGINT
FROM ai_usage_ledger
WHERE user_id = $1
  AND used_date = $2
  AND state = 'delivered'
