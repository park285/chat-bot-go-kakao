-- 해결(resolved) 행은 manual_review에서만 만들 수 있고(chatbot_inbox_resolution_guard) 그 상태를 떠날 수 없으므로,
-- 검사가 참이 될 수 있는 UPDATE는 status가 manual_review에서 바뀌는 경우뿐이다. claim·renew·complete마다 돌던
-- 행 단위 plpgsql 호출과 metadata PK 조회를 그 경우로 좁힌다. 함수 본문과 거절 오류는 그대로다.
-- 적용 전 운영에서 resolved_at이 있는데 status가 manual_review가 아닌 행이 0건인지 확인해야 한다.
DROP TRIGGER IF EXISTS chatbot_inbox_resolved_state_guard ON public.iris_webhook_inbox;
CREATE TRIGGER chatbot_inbox_resolved_state_guard
    BEFORE UPDATE OF status ON public.iris_webhook_inbox
    FOR EACH ROW
    WHEN (OLD.status = 'manual_review' AND NEW.status IS DISTINCT FROM 'manual_review')
    EXECUTE FUNCTION check_chatbot_inbox_resolved_state();
