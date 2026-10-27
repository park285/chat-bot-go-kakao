-- draw 만료 전이와 charged 환불의 정본이다. lease가 지난 reserved는 released(환불), provider_started는
-- outcome_unknown(환불 없음)으로 종결한다. 호출자가 먼저 잠근 draw이거나 이 UPDATE가 잠그는 draw만 바꾼다.
WITH expired AS (
    UPDATE draw_operations
    SET state = CASE WHEN state = 'reserved' THEN 'released' ELSE 'outcome_unknown' END,
        terminal_at = now(), updated_at = now(),
        terminal_reason = CASE WHEN state = 'reserved' THEN 'unattempted_lease_expired' ELSE 'provider_claim_expired' END
    WHERE message_id = ANY($1::text[]) AND state IN ('reserved', 'provider_started') AND claim_expires_at <= now()
    RETURNING message_id, user_id, quota_date, charged, state
), refunds AS (
    SELECT user_id, quota_date, count(message_id) AS amount
    FROM expired
    WHERE charged AND state = 'released'
    GROUP BY user_id, quota_date
), refunded AS (
    UPDATE image_quota_usage q SET usage_count = GREATEST(0, q.usage_count - r.amount)
    FROM refunds r WHERE q.user_id = r.user_id AND q.used_date = r.quota_date
)
SELECT count(message_id) FROM expired
