SELECT id
FROM mention_digest_claims
WHERE room_id = $1
  AND target_user_id = $2
  AND state IN ('preparing', 'ready')
LIMIT 1;
