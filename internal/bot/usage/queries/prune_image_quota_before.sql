DELETE FROM image_quota_usage
WHERE (user_id, used_date) IN (
    SELECT user_id, used_date
    FROM image_quota_usage
    WHERE used_date < $1
      AND NOT EXISTS (
          SELECT 1 FROM draw_operations d
          WHERE d.user_id=image_quota_usage.user_id AND d.quota_date=image_quota_usage.used_date
            AND d.charged AND d.state IN ('reserved','provider_started','outcome_unknown')
      )
    ORDER BY used_date, user_id
    LIMIT $2
)
