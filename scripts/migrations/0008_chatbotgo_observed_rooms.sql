-- 출처: internal/bot/profile/nickname_repo_postgres.go nicknameHistoryDDL
CREATE TABLE IF NOT EXISTS chatbotgo_observed_rooms (
    room_id       TEXT        PRIMARY KEY,
    first_seen_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
