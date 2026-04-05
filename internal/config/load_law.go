package config

func applyLawBotEnvConfig(cfg *Config) {
	cfg.LawBotBeopmangURL = env("LAW_BOT_BEOPMANG_URL", "https://api.beopmang.org/api/v4")
	cfg.LawBotMaxArticles = envInt("LAW_BOT_MAX_ARTICLES", 30)
	cfg.LawBotMaxCases = envInt("LAW_BOT_MAX_CASES", 3)
}
