WITH reservation AS (
    INSERT INTO image_quota_usage AS quota (user_id, used_date, usage_count)
    SELECT $1, $2, 1
    WHERE $3 >= 1
    ON CONFLICT (user_id, used_date)
    DO UPDATE SET usage_count = quota.usage_count + 1
    WHERE quota.usage_count < $3
    RETURNING TRUE AS allowed, NEW.usage_count AS used
)
SELECT allowed, used
FROM reservation
UNION ALL
SELECT FALSE,
       COALESCE((
           SELECT usage_count
           FROM image_quota_usage
           WHERE user_id = $1
             AND used_date = $2
       ), 0)
WHERE NOT EXISTS (SELECT 1 FROM reservation)
LIMIT 1
