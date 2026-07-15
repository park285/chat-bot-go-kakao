SELECT count(*)
FROM (
    SELECT 1
    FROM mention_inbox_items
    WHERE state = 'pending'
    LIMIT 10000
) AS bounded_pending;
