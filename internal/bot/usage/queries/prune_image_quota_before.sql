DELETE FROM image_quota_usage
WHERE (user_id, used_date) IN (
    SELECT user_id, used_date
    FROM image_quota_usage
    WHERE used_date < $1
    ORDER BY used_date, user_id
    LIMIT $2
)
