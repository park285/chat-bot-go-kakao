UPDATE session_deletion_tombstones
SET state = 'deleted',
    deleted_at = CASE WHEN state = 'deleting' THEN ?2 ELSE deleted_at END
WHERE session_id = ?1
  AND state IN ('deleting', 'deleted')
