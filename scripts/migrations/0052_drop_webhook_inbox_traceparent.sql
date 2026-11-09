-- Jaeger 퇴역으로 trace context를 더 쓰거나 읽지 않는다. 적용 뒤에는 traceparent를 기록하고 기동 검증에서
-- 이 열을 요구하던 이전 binary로 되돌릴 수 없다. 서비스를 정지한 점검 창에서 적용한다.
ALTER TABLE public.chatbot_webhook_inbox_metadata DROP COLUMN IF EXISTS traceparent;
