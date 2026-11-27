UPDATE draw_operations
SET state = CASE WHEN state = 'reserved' THEN 'released' ELSE 'outcome_unknown' END,
    terminal_at = ?2, updated_at = ?2,
    terminal_reason = CASE WHEN state = 'reserved' THEN 'unattempted_lease_expired' ELSE 'provider_claim_expired' END
WHERE message_id IN (SELECT ids.value FROM json_each(?1) AS ids)
  AND state IN ('reserved', 'provider_started') AND claim_expires_at <= ?2
RETURNING user_id, quota_date, charged, state
