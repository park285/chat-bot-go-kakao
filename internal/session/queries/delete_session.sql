WITH owner AS MATERIALIZED (
    SELECT session_id FROM session_metadata WHERE room_id=$1 AND user_id=$2 AND session_id=$3
      AND EXISTS (SELECT FROM session_deletion_tombstones WHERE session_id=$3) FOR KEY SHARE
), parts AS (
    DELETE FROM session_context_parts WHERE session_id IN (SELECT session_id FROM owner)
), active AS (
    DELETE FROM session_catalog_active WHERE room_id=$1 AND user_id=$2 AND session_id IN (SELECT session_id FROM owner)
), members AS (
    DELETE FROM session_catalog_index WHERE room_id=$1 AND user_id=$2 AND session_id IN (SELECT session_id FROM owner)
) SELECT EXISTS (SELECT FROM owner)
