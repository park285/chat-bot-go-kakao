INSERT INTO session_deletion_tombstones (session_id, state)
VALUES ($1, 'deleting')
ON CONFLICT (session_id) DO SELECT
RETURNING state
