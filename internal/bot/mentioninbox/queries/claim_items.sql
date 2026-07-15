UPDATE mention_inbox_items
SET state = 'claimed',
    claim_id = $1,
    updated_at = $3
WHERE id = ANY($2::bigint[])
  AND state = 'pending';
