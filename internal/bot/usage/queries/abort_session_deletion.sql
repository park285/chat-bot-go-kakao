DELETE FROM session_deletion_tombstones
WHERE session_id = ?1 AND state = 'deleting'
