-- 읽거나 쓰는 런타임 코드가 없는 호환 객체를 한 번에 제거한다. 적용 뒤에는 summary 열에 ''를 쓰던 이전
-- binary로 되돌릴 수 없다. 서비스를 정지한 점검 창에서 적용하므로 인덱스도 CONCURRENTLY 없이 지운다.
-- session_metadata.summary: 이전 binary rollback만을 위해 ''로 기록하던 열이다.
ALTER TABLE public.session_metadata DROP COLUMN IF EXISTS summary;
-- idx_question_reply_outbox_retention: 보존 정리는 상태별 부분 인덱스를 쓰므로 소비 쿼리가 없다.
DROP INDEX IF EXISTS public.idx_question_reply_outbox_retention;
-- chatbotgo_observed_rooms: v4.0.0에서 수집 경로를 지운 뒤 rollback용으로만 남긴 테이블이다.
DROP TABLE IF EXISTS public.chatbotgo_observed_rooms;
