UPDATE draw_operations SET state = ?3, updated_at = ?4,
    terminal_at = CASE WHEN ?3 = 'provider_started' THEN NULL ELSE ?4 END,
    terminal_reason = CASE ?3 WHEN 'provider_started' THEN '' WHEN 'outcome_unknown' THEN 'provider_or_delivery_uncertain' ELSE ?3 END
WHERE message_id = ?1 AND claim_token = ?2
  AND ((state = 'reserved' AND ?3 = 'released')
    OR (state = 'reserved' AND ?3 = 'provider_started' AND claim_expires_at > ?4)
    OR (state = 'reserved' AND ?3 = 'outcome_unknown')
    OR (state = 'provider_started' AND (?3 = 'outcome_unknown' OR (?3 IN ('handoff_completed', 'failed') AND claim_expires_at > ?4))))
RETURNING user_id, quota_date, charged, state
