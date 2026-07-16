ALTER TABLE mention_digest_claims
    ADD COLUMN IF NOT EXISTS first_attempt_at TIMESTAMPTZ;

CREATE OR REPLACE FUNCTION set_mention_digest_first_attempt_at()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
BEGIN
    IF NEW.attempts > 0 AND NEW.first_attempt_at IS NULL THEN
        NEW.first_attempt_at := COALESCE(NEW.last_attempt_at, NEW.updated_at, CURRENT_TIMESTAMP);
    END IF;

    RETURN NEW;
END;
$$;

DROP TRIGGER IF EXISTS trg_mention_digest_first_attempt_at ON mention_digest_claims;

CREATE TRIGGER trg_mention_digest_first_attempt_at
BEFORE INSERT OR UPDATE ON mention_digest_claims
FOR EACH ROW
EXECUTE FUNCTION set_mention_digest_first_attempt_at();

UPDATE mention_digest_claims
SET first_attempt_at = created_at
WHERE attempts > 0
  AND first_attempt_at IS NULL;
