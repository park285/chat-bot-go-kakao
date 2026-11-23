INSERT INTO public.chatbot_abuse_state AS state (subject, kind, value, expires_at)
VALUES ($1, 'vio', 1, clock_timestamp() + $2::bigint * interval '1 millisecond')
ON CONFLICT (subject, kind) DO UPDATE SET (value, expires_at) = (
    SELECT CASE WHEN state.expires_at <= tick.t THEN 1 ELSE state.value + 1 END,
        CASE WHEN state.expires_at > tick.t THEN state.expires_at ELSE tick.t + $2::bigint * interval '1 millisecond' END
    FROM (SELECT clock_timestamp() AS t) tick
)
RETURNING value
