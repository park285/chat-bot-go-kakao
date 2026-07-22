ALTER TABLE question_reply_outbox
    ADD COLUMN IF NOT EXISTS artifact_format TEXT NOT NULL DEFAULT '',
    ADD COLUMN IF NOT EXISTS artifact_file_name TEXT NOT NULL DEFAULT '',
    ADD COLUMN IF NOT EXISTS artifact_content_type TEXT NOT NULL DEFAULT '',
    ADD COLUMN IF NOT EXISTS artifact_content BYTEA NOT NULL DEFAULT ''::bytea;

ALTER TABLE question_reply_outbox
    DROP CONSTRAINT IF EXISTS question_reply_outbox_artifact_consistent;

ALTER TABLE question_reply_outbox
    ADD CONSTRAINT question_reply_outbox_artifact_consistent CHECK (
        (
            artifact_format = ''
            AND artifact_file_name = ''
            AND artifact_content_type = ''
            AND octet_length(artifact_content) = 0
        )
        OR
        (
            artifact_format IN ('html', 'txt', 'csv', 'code')
            AND btrim(artifact_file_name) <> ''
            AND btrim(artifact_content_type) <> ''
            AND octet_length(artifact_content) BETWEEN 1 AND 262144
        )
    ) NOT VALID;

ALTER TABLE question_reply_outbox
    VALIDATE CONSTRAINT question_reply_outbox_artifact_consistent;
