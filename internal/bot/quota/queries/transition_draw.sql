WITH changed AS (
 UPDATE draw_operations SET state=$3, updated_at=now(),
 terminal_at=CASE WHEN $3='provider_started' THEN NULL ELSE now() END,
 terminal_reason=CASE $3 WHEN 'provider_started' THEN '' WHEN 'outcome_unknown' THEN 'provider_or_delivery_uncertain' ELSE $3 END
 WHERE message_id=$1 AND claim_token=$2
 AND ((state='reserved' AND $3='released')
 OR (state='reserved' AND $3='provider_started' AND claim_expires_at>now())
 OR (state='reserved' AND $3='outcome_unknown')
 OR (state='provider_started' AND ($3='outcome_unknown' OR ($3 IN ('handoff_completed','failed') AND claim_expires_at>now()))))
 RETURNING user_id, quota_date, charged, state
), released AS (
 UPDATE image_quota_usage q SET usage_count=GREATEST(0,q.usage_count-1)
 FROM changed c WHERE c.state='released' AND c.charged AND q.user_id=c.user_id AND q.used_date=c.quota_date
)
SELECT EXISTS (SELECT 1 FROM changed)
