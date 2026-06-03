-- 출처: internal/bot/quota/quota_repo_postgres.go quotaDDL
CREATE TABLE IF NOT EXISTS image_quota_usage (
    user_id     TEXT NOT NULL,
    used_date   DATE NOT NULL,
    usage_count INT  NOT NULL DEFAULT 0,
    PRIMARY KEY (user_id, used_date)
);
