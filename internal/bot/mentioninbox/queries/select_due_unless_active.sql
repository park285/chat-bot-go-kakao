WITH active AS (
    SELECT id
    FROM mention_digest_claims
    WHERE room_id = $1
      AND target_user_id = $2
      AND state IN ('preparing', 'ready')
    LIMIT 1
),
due AS (
    SELECT id
    FROM mention_inbox_items
    WHERE room_id = $1
      AND target_user_id = $2
      AND state = 'pending'
      AND mentioned_at <= $3
      AND NOT EXISTS (SELECT 1 FROM active)
    ORDER BY mentioned_at, id
    LIMIT $4
    FOR UPDATE SKIP LOCKED
)
SELECT EXISTS (SELECT 1 FROM active) AS active_claim,
       ARRAY(SELECT id FROM due) AS due_item_ids;
