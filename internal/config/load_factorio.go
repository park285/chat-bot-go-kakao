package config

import "strings"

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
	cfg.FactorioModWikis = parseModWikis(env("FACTORIO_MOD_WIKIS", ""))
}

// parseModWikis는 "prefix|apiURL|pageBase|cat1,cat2;..." 형식의 문자열을 파싱한다.
func parseModWikis(raw string) []ModWikiSource {
	raw = strings.TrimSpace(raw)
	if raw == "" {
		return nil
	}

	var sources []ModWikiSource

	for entry := range strings.SplitSeq(raw, ";") {
		src := parseModWikiEntry(strings.TrimSpace(entry))
		if src.SourcePrefix != "" && src.APIURL != "" {
			sources = append(sources, src)
		}
	}

	return sources
}

func parseModWikiEntry(entry string) ModWikiSource {
	parts := strings.SplitN(entry, "|", 4) //nolint:mnd // prefix|apiURL|pageBase|categories 4분할.
	if len(parts) < 4 {
		return ModWikiSource{}
	}

	return ModWikiSource{
		SourcePrefix: strings.TrimSpace(parts[0]),
		APIURL:       strings.TrimSpace(parts[1]),
		PageBaseURL:  strings.TrimSpace(parts[2]),
		Categories:   splitCategories(strings.TrimSpace(parts[3])),
	}
}

func splitCategories(raw string) []string {
	if raw == "" {
		return nil
	}

	var categories []string

	for cat := range strings.SplitSeq(raw, ",") {
		trimmed := strings.TrimSpace(cat)
		if trimmed != "" {
			categories = append(categories, trimmed)
		}
	}

	return categories
}

func applyFactorioRoleEnvConfig(cfg *Config, role string) {
	switch role {
	case "factorio-bot":
		applyFactorioBotEnvConfig(cfg)
	case "factorio-ingest":
		applyFactorioIngestEnvConfig(cfg)
	}
}
