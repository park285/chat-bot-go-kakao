-- 호출 transaction이 inbox 후보를 먼저 잠근다. 잠긴 draw나 살아 있는 draw lease는 건드리지 않는다.
WITH locked_draws AS MATERIALIZED (
    SELECT d.message_id, d.state, d.claim_expires_at
    FROM draw_operations d
    JOIN iris_webhook_inbox i ON i.message_id = d.message_id
    WHERE i.scope = $1 AND i.id = ANY($2::bigint[])
    ORDER BY d.message_id
    FOR UPDATE OF d SKIP LOCKED
), eligible AS MATERIALIZED (
    SELECT i.id, i.message_id, i.attempts, d.state AS draw_state
    FROM iris_webhook_inbox i
    LEFT JOIN locked_draws d ON d.message_id = i.message_id
    WHERE i.scope = $1 AND i.id = ANY($2::bigint[])
      AND (d.message_id IS NOT NULL OR NOT EXISTS (
          SELECT 1 FROM draw_operations other WHERE other.message_id = i.message_id
      ))
      AND (d.state IS NULL OR d.state NOT IN ('reserved', 'provider_started') OR d.claim_expires_at <= now())
), expired AS (
    UPDATE draw_operations d
    SET state = CASE WHEN d.state = 'reserved' THEN 'released' ELSE 'outcome_unknown' END,
        terminal_at = now(), updated_at = now(),
        terminal_reason = CASE WHEN d.state = 'reserved' THEN 'unattempted_lease_expired' ELSE 'provider_claim_expired' END
    FROM eligible e
    WHERE d.message_id = e.message_id AND d.state IN ('reserved', 'provider_started')
      AND d.claim_expires_at <= now()
    RETURNING d.message_id, d.user_id, d.quota_date, d.charged, d.state
), refunds AS (
    SELECT user_id, quota_date, count(message_id) AS amount
    FROM expired WHERE charged AND state = 'released'
    GROUP BY user_id, quota_date
), refunded AS (
    UPDATE image_quota_usage q SET usage_count = GREATEST(0, q.usage_count - r.amount)
    FROM refunds r WHERE q.user_id = r.user_id AND q.used_date = r.quota_date
), classified AS (
    SELECT id,
        CASE
            WHEN draw_state IN ('provider_started', 'outcome_unknown') THEN 'manual_review'
            WHEN draw_state IN ('handoff_completed', 'failed') OR $3::boolean THEN 'completed'
            WHEN $4 > 0 AND attempts >= $4 THEN 'manual_review'
            ELSE 'pending'
        END AS status,
        CASE
            WHEN draw_state IN ('provider_started', 'outcome_unknown') THEN 'outcome_unknown'
            WHEN draw_state IN ('handoff_completed', 'failed') THEN NULL
            WHEN $3::boolean THEN 'inbox age exceeded'
            WHEN $4 > 0 AND attempts >= $4 THEN 'processing lease expired; max attempts exhausted'
            ELSE NULL
        END AS reason
    FROM eligible
), changed AS (
    UPDATE iris_webhook_inbox i
    SET status = c.status,
        payload = CASE WHEN c.status = 'pending' THEN i.payload ELSE '{}'::jsonb END,
        claim_token = NULL, lease_until = NULL,
        terminal_at = CASE WHEN c.status = 'pending' THEN NULL ELSE now() END,
        terminal_reason = c.reason, available_at = now(), updated_at = now()
    FROM classified c WHERE i.id = c.id
    RETURNING i.id, i.status, i.terminal_reason
), metadata AS (
    UPDATE chatbot_webhook_inbox_metadata m
    SET last_error = CASE WHEN c.status = 'pending' THEN 'processing lease expired' ELSE COALESCE(c.terminal_reason, '') END,
        retry_scheduled = c.status = 'pending'
    FROM changed c WHERE m.inbox_id = c.id
    RETURNING m.inbox_id
)
SELECT count(id) FILTER (WHERE status = 'pending'),
       count(id) FILTER (WHERE status = 'manual_review'),
       count(id) FILTER (WHERE terminal_reason = 'outcome_unknown'),
       count(id) FILTER (WHERE status = 'completed' AND terminal_reason IS NULL),
       count(id) FILTER (WHERE terminal_reason = 'inbox age exceeded'),
       (SELECT count(inbox_id) FROM metadata)
FROM changed
