WITH expired AS (
 UPDATE draw_operations SET state=CASE WHEN state='reserved' THEN 'released' ELSE 'outcome_unknown' END,
 terminal_at=now(), updated_at=now(),
 terminal_reason=CASE WHEN state='reserved' THEN 'unattempted_lease_expired' ELSE 'provider_claim_expired' END
 WHERE message_id=$1 AND state IN ('reserved','provider_started') AND claim_expires_at<=now()
 RETURNING user_id, quota_date, charged, state
)
UPDATE image_quota_usage q SET usage_count=GREATEST(0,q.usage_count-1)
FROM expired e WHERE e.charged AND e.state='released' AND q.user_id=e.user_id AND q.used_date=e.quota_date
