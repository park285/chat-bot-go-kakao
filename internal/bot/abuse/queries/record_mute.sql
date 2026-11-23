INSERT INTO public.chatbot_abuse_state AS state (subject, kind, value, expires_at)
VALUES ($1, 'mute', 1, clock_timestamp() + $2::bigint * interval '1 millisecond')
ON CONFLICT (subject, kind) DO UPDATE SET expires_at = EXCLUDED.expires_at
