-- 호출 transaction이 잠근 inbox 후보를 RecoveryReconciler가 돌려준 draw 증거($5 message_id, $6 전이 전 상태)로
-- 분류한다. draw 상태 기계와 환불은 reconciler가 소유하고, 여기서는 attempts·age와 draw 증거만 본다.
-- $7은 다른 transaction이 잡았거나 lease가 살아 있는 draw의 message_id이며 다음 유지보수까지 원래 상태를 보존한다.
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
