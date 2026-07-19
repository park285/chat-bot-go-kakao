WITH target AS (
    SELECT session_id
    FROM session_metadata
    WHERE session_id = $1
),
application AS (
    INSERT INTO session_turn_applications (session_id, canonical_message_id)
    SELECT session_id, $2
    FROM target
    ON CONFLICT (canonical_message_id) DO NOTHING
    RETURNING session_id
),
updated AS (
    UPDATE session_metadata AS metadata
    SET turn_count = metadata.turn_count + 1,
        preview = COALESCE(NULLIF($3, ''), metadata.preview),
        updated_at = now()
    FROM application
    WHERE metadata.session_id = application.session_id
    RETURNING metadata.session_id
)
SELECT EXISTS (SELECT 1 FROM target), EXISTS (SELECT 1 FROM updated)
