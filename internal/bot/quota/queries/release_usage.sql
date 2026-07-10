UPDATE image_quota_usage
SET usage_count = GREATEST(usage_count - 1, 0)
WHERE user_id = $1 AND used_date = $2
