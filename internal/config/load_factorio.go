package config

func applyFactorioBotEnvConfig(cfg *Config) {
	cfg.FactorioIrisToken = envOrFile("FACTORIO_BOT_IRIS_TOKEN", "")
	cfg.FactorioIrisReplyURL = env("FACTORIO_BOT_IRIS_REPLY_URL", "")
	cfg.FactorioCLIProxyURL = env("FACTORIO_BOT_CLIPROXY_URL", "")
	cfg.FactorioCLIProxyModel = env("FACTORIO_BOT_CLIPROXY_MODEL", "")
	cfg.FactorioDBDSN = envOrFile("FACTORIO_BOT_DB_DSN", "")
	cfg.FactorioValkeyAddr = env("FACTORIO_BOT_VALKEY_ADDR", "localhost:6379")
	cfg.FactorioGeminiAPIKey = envOrFile("FACTORIO_BOT_GEMINI_API_KEY", "")
	cfg.FactorioGCPProject = env("FACTORIO_BOT_GCP_PROJECT", "")
	cfg.FactorioGCPLocation = env("FACTORIO_BOT_GCP_LOCATION", "us-central1")
	cfg.FactorioSearchTopK = envInt("FACTORIO_BOT_SEARCH_TOP_K", 5)
	cfg.FactorioSearchMinScore = envFloat("FACTORIO_BOT_SEARCH_MIN_SCORE", 0.3)
	cfg.FactorioListenAddr = env("FACTORIO_BOT_LISTEN_ADDR", ":8081")
}

func applyFactorioIngestEnvConfig(cfg *Config) {
	applyFactorioBotEnvConfig(cfg)

	cfg.FactorioWikiBaseURL = env("FACTORIO_WIKI_BASE_URL", "https://wiki.factorio.com/api.php")

	if categories := envList("FACTORIO_WIKI_CATEGORIES"); len(categories) > 0 {
		cfg.FactorioWikiCategories = categories
	} else {
		cfg.FactorioWikiCategories = []string{"Items", "Recipes", "Mechanics"}
	}

	cfg.FactorioMarkdownDir = env("FACTORIO_MARKDOWN_DIR", "data/factorio")
}

func applyFactorioRoleEnvConfig(cfg *Config, role string) {
	switch role {
	case "factorio-bot":
		applyFactorioBotEnvConfig(cfg)
	case "factorio-ingest":
		applyFactorioIngestEnvConfig(cfg)
	}
}
