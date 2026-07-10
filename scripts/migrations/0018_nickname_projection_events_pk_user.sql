-- 합성 source_log_id 해시 충돌 시 ON CONFLICT가 타 사용자 이벤트를 덮어써 이력이 오귀속되므로
-- PK에 user_id를 포함한다. projection은 TTL 5분 재구축형 캐시라 TRUNCATE 후 PK 교체가 안전하며,
-- DROP→ADD 순서라 파일 중간 실패 재시도에도 멱등하다.
TRUNCATE nickname_projection_events;

ALTER TABLE nickname_projection_events
    DROP CONSTRAINT IF EXISTS nickname_projection_events_pkey;

ALTER TABLE nickname_projection_events
    ADD PRIMARY KEY (room_id, user_id, source_log_id);
