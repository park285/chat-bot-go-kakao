SELECT count(*) FROM unnest($3::text[],$4::bigint[],$5::text[]) s(k,n,b)
JOIN session_context_items i ON i.session_id=$1 AND i.part=$2 AND i.item_key=s.k
AND i.ordinal IS NOT DISTINCT FROM nullif(s.n,0) AND i.body=s.b
