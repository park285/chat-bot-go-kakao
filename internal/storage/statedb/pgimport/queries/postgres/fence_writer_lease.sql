WITH previous AS (SELECT owner_token FROM public.chatbot_writer_lease WHERE singleton)
INSERT INTO public.chatbot_writer_lease AS lease (singleton, owner_token, expires_at)
VALUES (true, $1, 'infinity')
ON CONFLICT (singleton) DO UPDATE SET owner_token = EXCLUDED.owner_token, expires_at = EXCLUDED.expires_at
WHERE lease.expires_at <= clock_timestamp() OR lease.owner_token = EXCLUDED.owner_token
RETURNING coalesce((SELECT owner_token = $1 FROM previous), false)
