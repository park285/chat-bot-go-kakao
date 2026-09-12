-- 준비 실패 안내를 생성 답변과 구분해 동일 outbox에서 정확히 복원한다.
ALTER TABLE question_reply_outbox
    ADD COLUMN IF NOT EXISTS reply_kind TEXT NOT NULL DEFAULT 'answer';

ALTER TABLE question_reply_outbox
    DROP CONSTRAINT IF EXISTS question_reply_outbox_kind_valid;

ALTER TABLE question_reply_outbox
    ADD CONSTRAINT question_reply_outbox_kind_valid
        CHECK (reply_kind IN ('answer', 'notice')) NOT VALID;

ALTER TABLE question_reply_outbox
    VALIDATE CONSTRAINT question_reply_outbox_kind_valid;

ALTER TABLE question_reply_outbox
    DROP CONSTRAINT IF EXISTS question_reply_outbox_notice_no_effects;

ALTER TABLE question_reply_outbox
    ADD CONSTRAINT question_reply_outbox_notice_no_effects CHECK (
        reply_kind <> 'notice'
        OR (
            storage_text = ''
            AND artifact_format = ''
            AND artifact_file_name = ''
            AND artifact_content_type = ''
            AND octet_length(artifact_content) = 0
            AND input_tokens = 0
            AND output_tokens = 0
            AND total_tokens = 0
            AND cached_input_tokens = 0
            AND reasoning_output_tokens = 0
            AND model = ''
            AND active_session_id = ''
            AND session_thread_id = ''
        )
    ) NOT VALID;

ALTER TABLE question_reply_outbox
    VALIDATE CONSTRAINT question_reply_outbox_notice_no_effects;
