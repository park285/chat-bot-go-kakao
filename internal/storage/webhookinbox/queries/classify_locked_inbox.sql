WITH draws AS (
    SELECT message_id, state FROM unnest($5::text[], $6::text[]) AS draw(message_id, state)
)
SELECT i.id, i.message_id, COALESCE(i.claim_token, ''), i.attempts, i.lease_until,
    CASE
        WHEN d.state IN ('provider_started', 'outcome_unknown') THEN 'manual_review'
        WHEN d.state IN ('handoff_completed', 'failed') OR $3::boolean THEN 'completed'
        WHEN $4 > 0 AND i.attempts >= $4 THEN 'manual_review'
        ELSE 'pending'
    END,
    CASE
        WHEN d.state IN ('provider_started', 'outcome_unknown') THEN 'outcome_unknown'
        WHEN d.state IN ('handoff_completed', 'failed') THEN ''
        WHEN $3::boolean THEN 'inbox age exceeded'
        WHEN $4 > 0 AND i.attempts >= $4 THEN 'processing lease expired; max attempts exhausted'
        ELSE ''
    END
FROM iris_webhook_inbox i
LEFT JOIN draws d ON d.message_id = i.message_id
WHERE i.scope = $1 AND i.id = ANY($2::bigint[]) AND i.message_id <> ALL($7::text[])
