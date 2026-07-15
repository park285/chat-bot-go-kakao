WITH selected AS (
    SELECT id
    FROM mention_inbox_items
    WHERE consumed_at < $1
      AND state IN ('delivered', 'ignored')
    ORDER BY consumed_at, id
    LIMIT $2
    FOR UPDATE SKIP LOCKED
)
DELETE FROM mention_inbox_items AS item
USING selected
WHERE item.id = selected.id;
