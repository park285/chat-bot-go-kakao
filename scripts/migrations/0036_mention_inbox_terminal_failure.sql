ALTER TABLE mention_digest_claims
    DROP CONSTRAINT IF EXISTS mention_digest_claims_state_valid,
    DROP CONSTRAINT IF EXISTS mention_digest_claims_state_consistent,
    ADD CONSTRAINT mention_digest_claims_state_valid
        CHECK (state IN ('preparing', 'ready', 'delivered', 'failed')),
    ADD CONSTRAINT mention_digest_claims_state_consistent CHECK (
        (state = 'preparing' AND markdown_body IS NULL AND body_sha256 IS NULL AND completed_at IS NULL)
        OR (state = 'ready' AND markdown_body IS NOT NULL AND body_sha256 IS NOT NULL AND completed_at IS NULL)
        OR (state = 'delivered' AND markdown_body IS NOT NULL AND body_sha256 IS NOT NULL AND completed_at IS NOT NULL)
        OR (state = 'failed' AND completed_at IS NOT NULL AND (
            (markdown_body IS NULL AND body_sha256 IS NULL)
            OR (markdown_body IS NOT NULL AND body_sha256 IS NOT NULL)
        ))
    );

ALTER TABLE mention_inbox_items
    DROP CONSTRAINT IF EXISTS mention_inbox_items_resolution_reason_valid,
    DROP CONSTRAINT IF EXISTS mention_inbox_items_state_consistent,
    ADD CONSTRAINT mention_inbox_items_resolution_reason_valid
        CHECK (resolution_reason IN ('', 'recent_return', 'expired', 'delivered', 'permanent_failure')),
    ADD CONSTRAINT mention_inbox_items_state_consistent CHECK (
        (state = 'pending' AND claim_id IS NULL AND consumed_at IS NULL AND resolution_reason = '')
        OR (state = 'claimed' AND claim_id IS NOT NULL AND consumed_at IS NULL AND resolution_reason = '')
        OR (state = 'delivered' AND claim_id IS NOT NULL AND consumed_at IS NOT NULL AND resolution_reason = 'delivered')
        OR (state = 'ignored' AND claim_id IS NULL AND consumed_at IS NOT NULL AND resolution_reason IN ('recent_return', 'expired', 'permanent_failure'))
    );
