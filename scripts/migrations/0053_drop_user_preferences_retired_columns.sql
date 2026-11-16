-- 사용자 모델·온도 설정 퇴역 뒤 읽거나 쓰는 런타임 코드가 없다. 적용 뒤에는 기존 행의 값이 영구 삭제되고
-- 이 열을 쓰던 이전 binary로 되돌릴 수 없다. 서비스를 정지한 점검 창에서 적용한다.
ALTER TABLE public.user_preferences
    DROP COLUMN IF EXISTS chat_model,
    DROP COLUMN IF EXISTS chat_temperature;
