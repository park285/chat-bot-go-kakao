-- Read-only, count-only evidence for the persisted/wire legacy cutover.
SELECT count(id) AS active_pre_cutover_webhook_rows
FROM webhook_inbox
WHERE status IN ('pending', 'processing', 'retry');

SELECT count(id) AS active_pre_cutover_null_ordering_rows
FROM webhook_inbox
WHERE status IN ('pending', 'processing', 'retry')
  AND ordering_partition IS NULL;

SELECT
    (SELECT count(session_id)
     FROM session_metadata
     WHERE btrim(model) <> ''
        OR temperature IS NOT NULL)
    +
    (SELECT count(user_id)
     FROM user_preferences
     WHERE btrim(chat_model) <> ''
        OR chat_temperature IS NOT NULL)
    AS persisted_model_or_temperature_values;
