SELECT i.id, i.message_id, coalesce(i.claim_token, ''), i.attempts, i.lease_until,
    CASE
        WHEN d.value IN ('provider_started', 'outcome_unknown') THEN 'manual_review'
        WHEN d.value IN ('handoff_completed', 'failed') OR ?3 THEN 'completed'
        WHEN ?4 > 0 AND i.attempts >= ?4 THEN 'manual_review'
        ELSE 'pending'
    END,
    CASE
        WHEN d.value IN ('provider_started', 'outcome_unknown') THEN 'outcome_unknown'
        WHEN d.value IN ('handoff_completed', 'failed') THEN ''
        WHEN ?3 THEN 'inbox age exceeded'
        WHEN ?4 > 0 AND i.attempts >= ?4 THEN 'processing lease expired; max attempts exhausted'
        ELSE ''
    END
FROM iris_webhook_inbox AS i
LEFT JOIN json_each(?5) AS d ON d.key = i.message_id
WHERE i.scope = ?1
  AND i.id IN (SELECT ids.value FROM json_each(?2) AS ids)
  AND i.message_id NOT IN (SELECT blocked.value FROM json_each(?6) AS blocked)
