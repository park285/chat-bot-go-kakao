UPDATE mention_digest_claims
SET attempts = attempts + 1,
    last_attempt_at = $2,
    updated_at = $2
WHERE id = $1
  AND state = 'ready';
