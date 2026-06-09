package config

import "github.com/park285/shared-go/pkg/envutil"

func applyLawBotEnvConfig(cfg *Config) {
	cfg.LawBotBeopmangURL = envutil.String("LAW_BOT_BEOPMANG_URL", "https://api.beopmang.org/api/v4")
	cfg.LawBotMaxArticles = envutil.Int("LAW_BOT_MAX_ARTICLES", 30)
	cfg.LawBotMaxCases = envutil.Int("LAW_BOT_MAX_CASES", 3)
}
