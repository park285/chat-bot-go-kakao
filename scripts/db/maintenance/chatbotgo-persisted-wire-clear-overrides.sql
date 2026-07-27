-- Destructive maintenance artifact. Run only after an approved backup and scoped live-write authorization.
\set ON_ERROR_STOP on

BEGIN;
SET LOCAL lock_timeout = '5s';
SET LOCAL statement_timeout = '30s';

WITH cleared_session_metadata AS (
    UPDATE session_metadata
    SET model = '',
        temperature = NULL
    WHERE btrim(model) <> ''
       OR temperature IS NOT NULL
    RETURNING session_id
)
SELECT count(session_id) AS cleared_session_metadata_overrides
FROM cleared_session_metadata;

WITH cleared_user_preferences AS (
    UPDATE user_preferences
    SET chat_model = '',
        chat_temperature = NULL
    WHERE btrim(chat_model) <> ''
       OR chat_temperature IS NOT NULL
    RETURNING user_id
)
SELECT count(user_id) AS cleared_user_preference_overrides
FROM cleared_user_preferences;

COMMIT;
