INSERT INTO public.chatbot_writer_lease AS lease (singleton, owner_token, expires_at)
VALUES (true, $1, clock_timestamp() + $2::bigint * interval '1 millisecond')
ON CONFLICT (singleton) DO UPDATE SET owner_token = EXCLUDED.owner_token,
    expires_at = clock_timestamp() + $2::bigint * interval '1 millisecond'
WHERE lease.expires_at <= clock_timestamp()
