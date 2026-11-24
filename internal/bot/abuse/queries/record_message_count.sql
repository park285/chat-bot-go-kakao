INSERT INTO public.chatbot_abuse_state AS state (subject, kind, value, expires_at)
VALUES ($1, 'mc', 1, clock_timestamp() + $2::bigint * interval '1 millisecond')
ON CONFLICT (subject, kind) DO UPDATE SET
    value = CASE WHEN state.expires_at <= clock_timestamp() THEN 1 ELSE state.value + 1 END,
    expires_at = clock_timestamp() + $2::bigint * interval '1 millisecond'
RETURNING value
