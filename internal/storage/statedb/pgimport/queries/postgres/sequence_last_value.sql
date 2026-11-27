SELECT seq IS NOT NULL, coalesce(has_sequence_privilege(seq, 'SELECT, USAGE'), false),
    coalesce(pg_sequence_last_value(seq::regclass), 0)
FROM (SELECT pg_get_serial_sequence(format('public.%I', $1::text), $2::text) AS seq) AS serial
