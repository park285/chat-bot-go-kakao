-- 기존 저장 요청은 같은 clientRequestId의 평문 semantic hash를 보존한다.
-- 새 답변 staging과 새 digest 준비만 rich_text를 명시적으로 true로 기록한다.
ALTER TABLE question_reply_outbox
    ADD COLUMN IF NOT EXISTS rich_text BOOLEAN NOT NULL DEFAULT false;

ALTER TABLE mention_digest_claims
    ADD COLUMN IF NOT EXISTS rich_text BOOLEAN NOT NULL DEFAULT false;
