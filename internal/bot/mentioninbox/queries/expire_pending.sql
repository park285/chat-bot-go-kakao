WITH selected AS (
    SELECT id
    FROM mention_inbox_items
    WHERE state = 'pending'
      AND mentioned_at < $1
    ORDER BY mentioned_at, id
    LIMIT $2
    FOR UPDATE SKIP LOCKED
)
UPDATE mention_inbox_items AS item
SET state = 'ignored',
    resolution_reason = 'expired',
    consumed_at = $3,
    updated_at = $3
FROM selected
WHERE item.id = selected.id;
