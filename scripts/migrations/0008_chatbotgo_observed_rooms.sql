-- 출처: internal/bot/profile/observed_rooms_repo_postgres.go observedRoomsDDL
CREATE TABLE IF NOT EXISTS chatbotgo_observed_rooms (
    room_id       TEXT        PRIMARY KEY,
    first_seen_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
