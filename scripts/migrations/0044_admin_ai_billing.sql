-- 기존 관측은 그대로 두고 이후 호출의 서비스 티어·과금 검색 수를 보존합니다.
ALTER TABLE admin_ai_observations
    ADD COLUMN IF NOT EXISTS billing jsonb NOT NULL DEFAULT '{}'::jsonb
    CHECK (jsonb_typeof(billing) = 'object');
