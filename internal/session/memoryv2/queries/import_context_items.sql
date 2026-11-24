INSERT INTO session_context_items(session_id,part,item_key,ordinal,body)
SELECT $1,$2,k,nullif(n,0),b FROM unnest($3::text[],$4::bigint[],$5::text[]) s(k,n,b)
ON CONFLICT (session_id,part,item_key) DO NOTHING
