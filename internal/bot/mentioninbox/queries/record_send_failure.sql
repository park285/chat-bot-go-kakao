UPDATE mention_digest_claims
SET attempts = attempts + 1,
    first_attempt_at = COALESCE(first_attempt_at, $2),
    last_attempt_at = $2,
    updated_at = $2,
    state = CASE WHEN attempts + 1 >= $3 THEN 'failed' ELSE state END,
    completed_at = CASE WHEN attempts + 1 >= $3 THEN $2 ELSE completed_at END
WHERE id = $1
  AND state = 'ready'
RETURNING attempts, state;
